package com.santavillage.village;
import java.util.ArrayList;
import java.util.List;

import com.santavillage.building.*;
import com.santavillage.character.*;
import com.santavillage.character.Character;

/**
 * Représente le village du Père Noël, gérant les bâtiments, la surface et la capacité d'accueil,
 * le placement ou transfert des personnages, ainsi que le point d'entrée de la simulation.
 */
public class SantaClausVillage {

    private Santa santaClaus;
    private double maximumSurface;
    private int maximumOccupancy;
    private List<Building> currentBuildings;

    /**
     * Crée un village du Père Noël avec ses limites de surface et de capacité.
     *
     * @param santaClaus instance du Père Noël associée au village
     * @param maximumSurface surface totale maximale autorisée pour les bâtiments
     * @param maximumOccupancy capacité maximale de personnages présents dans le village
     */
    public SantaClausVillage(Santa santaClaus, double maximumSurface, int maximumOccupancy) {
        this.santaClaus = santaClaus;
        this.maximumSurface = maximumSurface;
        this.maximumOccupancy = maximumOccupancy;
        this.currentBuildings = new ArrayList<>();
    }
    /**
     * @return le Père Noël associé au village
     */
    public Santa getSantaClaus() {
        return this.santaClaus;
    }

    /**
     * @return la surface maximale autorisée dans le village
     */
    public double getMaximumSurface() {
        return this.maximumSurface;
    }
    /**
     * @return la capacité maximale d'accueil du village
     */
    public int getMaximumOccupancy() {
        return this.maximumOccupancy;
    }
    /**
     * @return la liste des bâtiments actuellement présents dans le village
     */
    public List<Building> getCurrentBuildings() {
        return this.currentBuildings;
    }
    /**
     * Ajoute un bâtiment au village si sa surface ne dépasse pas la surface maximale restante.
     *
     * @param b bâtiment à ajouter
     * @return {@code true} si le bâtiment a été ajouté, {@code false} sinon
     */
    public boolean addBuilding(Building b) {
        if (b == null) {
            return false;
        }

        double currentSurface = 0;
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            currentSurface = currentSurface + this.currentBuildings.get(i).getArea();
        }

        if (currentSurface + b.getArea() > this.maximumSurface) {
            return false;
        }

        this.currentBuildings.add(b);
        return true;
    }
    /**
     * Retire un bâtiment du village.
     *
     * @param b bâtiment à retirer
     * @return {@code true} si le bâtiment était présent et a été retiré, {@code false} sinon
     */
    public boolean removeBuilding(Building b) {
        return this.currentBuildings.remove(b);
    }
    /**
     * Place un personnage dans un bâtiment du village si les conditions de présence et d'occupation le permettent.
     *
     * @param character personnage à placer
     * @param building bâtiment cible
     * @return {@code true} si le placement a réussi, {@code false} sinon
     */
    public boolean placeCharacter(Character character, Building building) {
        if (character == null || building == null) {
            System.out.println("Le personnage ou le bâtiment n'existe pas !");
            return false;
        }

        if (!this.currentBuildings.contains(building)) {
            System.out.println("Le bâtiment n'est pas dans le village !");
            return false;
        }

        if (this.getPresentVillagePopulation() >= this.maximumOccupancy) {
            System.out.println("Le village est plein !");
            return false;
        }

        if(building.admit(character)) {
            System.out.println(character.getName() + " a été placé dans " + building.getClass().getSimpleName() + ".");
            return true;
        } else {
            System.out.println("Impossible d'ajouter " + character.getName() + " au bâtiment.");
            return false;
        }

    }
    /**
     * Calcule le nombre total de personnages actuellement présents dans tous les bâtiments.
     *
     * @return population présente dans le village
     */
    public int getPresentVillagePopulation() {
        int total = 0;
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            total = total + this.currentBuildings.get(i).getCharacters().size();
        }
        return total;
    }
    /**
     * Calcule la magie totale du village via {@link ClockTower#computeTotalMagic(List)}.
     *
     * @return magie totale calculée sur les bâtiments actuels
     */
    public int getTotalMagic(){
        return ClockTower.getInstance().computeTotalMagic(currentBuildings);
    }
    /**
     * Récupère la liste de tous les personnages répartis dans les bâtiments du village.
     *
     * @return liste des personnages présents
     */
    public List<Character> getAllCharacters() {
        List<Character> allCharacters = new ArrayList<>();
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            Building building = this.currentBuildings.get(i);
            for (Character character : building.getCharacters()) {
                allCharacters.add(character);
            }
        }
        return allCharacters;
    }
    /**
     * Recherche le bâtiment contenant le personnage indiqué.
     *
     * @param character personnage recherché
     * @return le bâtiment contenant le personnage, ou {@code null} s'il n'est dans aucun bâtiment
     */
    public Building getBuildingOfCharacter(Character character) {
        for (Building building : this.currentBuildings) {
            if (building.getCharacters().contains(character)) {
                return building;
            }
        }
        return null;
    }
    /**
     * Transfère un personnage vers un autre bâtiment du village s'il peut y être admis.
     *
     * @param character personnage à déplacer
     * @param newBuilding bâtiment de destination
     * @return {@code true} si le transfert a réussi, {@code false} sinon
     */
    public boolean transferCharacter(Character character, Building newBuilding) {
        if (character == null || newBuilding == null) {
            System.out.println("Le personnage ou le bâtiment n'existe pas !");
            return false;
        }

        if (!this.currentBuildings.contains(newBuilding)) {
            System.out.println("Le nouveau bâtiment n'est pas dans le village !");
            return false;
        }

        Building currentBuilding = this.getBuildingOfCharacter(character);

        if (newBuilding == currentBuilding) {
            System.out.println(character.getName() + " est déjà dans " + newBuilding.getClass().getSimpleName() + ".");
            return false;
        }

        if (newBuilding.admit(character)) {
            currentBuilding.remove(character);
            System.out.println(character.getName() + " a été transféré de " + currentBuilding.getClass().getSimpleName() + " à " + newBuilding.getClass().getSimpleName() + ".");
            return true;
        } else {
            System.out.println("Impossible de transférer " + character.getName() + " au nouveau bâtiment.");
            return false;
        }
    }
    /**
     * Affiche sur la sortie standard la population totale présente dans le village.
     */
    public void showPresentVillagePopulation() {
        System.out.println("Population du village : " + this.getPresentVillagePopulation());
    }
    /**
     * Affiche les informations de chaque bâtiment du village.
     */
    public void showPopulationInAllBuildings() {
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            this.currentBuildings.get(i).display();
        }
    }

    public static void main(String[] args) {
        Santa santa = Santa.getInstance();

        SantaClausVillage village = new SantaClausVillage(santa, 1000.0, 100);

        ClockTower clockTower = ClockTower.getInstance();
        Workshop workShop = new Workshop(20, 4);
        ToyShop toyShop = new ToyShop(40, 8);
        PostOffice postOffice = new PostOffice(30, 6);
        Confectionery confectionery = new Confectionery(20, 3);
        DormitoryChalet dormitoryChalet = new DormitoryChalet(50, 10);
        Enclosure enclosure = new Enclosure(60, 12);
        MagicSchool magicSchool = new MagicSchool(70, 14);
        Playground playground = new Playground(25, 5);
        Storehouse storehouse = new Storehouse(35, 100);

        ChristmasFairy elf1 = new ChristmasFairy("Elfy", Gender.FEMALE, 100, 80);
        Goblin goblin1 = new Goblin("Gob", Gender.MALE, 30, 60);
        LivingSnowman snowman1 = new LivingSnowman("Snowy", Gender.MALE, 5, 50);
        NorthernSpirit spirit1 = new NorthernSpirit("Spirit", Gender.FEMALE, 150, 90);

        List<Lycanthrope> members = new ArrayList<>();

        Pack lycanthropePack = new Pack("Lycans", members);
        PostalElf elf2 = new PostalElf("Postich", Gender.MALE, 25, 100);
        Reindeer reindeer1 = new Reindeer("Rudolph", Gender.MALE, 50, 80);
        VisitingChild child1 = new VisitingChild("Léo", Gender.MALE, 10, 50);

        village.addBuilding(clockTower);
        village.addBuilding(workShop);
        village.addBuilding(toyShop);
        village.addBuilding(postOffice);
        village.addBuilding(confectionery);
        village.addBuilding(dormitoryChalet);
        village.addBuilding(enclosure);
        village.addBuilding(magicSchool);
        village.addBuilding(playground);
        village.addBuilding(storehouse);
        System.out.println("");
        village.placeCharacter(elf1, magicSchool);
        village.placeCharacter(goblin1, workShop);
        village.placeCharacter(snowman1, playground);
        village.placeCharacter(spirit1, magicSchool);
        village.placeCharacter(elf2, postOffice);
        village.placeCharacter(reindeer1, enclosure);
        village.placeCharacter(child1, dormitoryChalet);

        Simulation simulation = new Simulation(village, 5);
        simulation.startSimulation();

     }
}