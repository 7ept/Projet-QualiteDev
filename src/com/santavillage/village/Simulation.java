package com.santavillage.village;
import com.santavillage.building.*;
import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import com.santavillage.character.Character;
import com.santavillage.event.CharacterEventManager;
import com.santavillage.event.BuildingEventManager;
import com.santavillage.event.ReserveEventManager;
import com.santavillage.event.encounter.EncounterManager;
import com.santavillage.event.encounter.EncounterResult;

/**
 * Pilote le déroulement interactif de la simulation du village du Père Noël,
 * incluant les tours automatiques, les décisions du joueur et les conditions de fin de partie.
 */
public class Simulation {
    private final static double CHARACTER_EVENT_ODD = 0.3;
    private final static double BUILDING_EVENT_ODD = 0.15;
    private final static double RESERVE_EVENT_ODD = 0.1; 
    private final static double ENCOUNTER_EVENT_ODD = 1; // à changer pour le gameplay réel (pareil pour les autres odds)
    private final static int WIN_THRESHOLD = 600;
    private final static int LOSE_THRESHOLD = 300;

    private final SantaClausVillage village;
    private final int actionsPerRound;
    private final CharacterEventManager characterEvent;
    private final BuildingEventManager buildingEvent;
    private final ReserveEventManager reserveEvent;
    private final EncounterManager encounterManager;
    private int currentRound;
    private int remainingActions;
    private boolean gameOver;

    /**
     * Crée une simulation associée à un village et à un nombre d'actions par tour.
     *
     * @param village village du Père Noël simulé
     * @param actionsPerRound nombre d'actions disponibles pour le joueur à chaque tour
     */
     public Simulation(SantaClausVillage village, int actionsPerRound) {
        this.village = village;
        this.actionsPerRound = actionsPerRound;
        this.characterEvent = new CharacterEventManager();
        this.buildingEvent = new BuildingEventManager();
        this.reserveEvent = new ReserveEventManager();
        this.encounterManager = new EncounterManager();
        this.currentRound = 0;
        this.remainingActions = actionsPerRound;
        this.gameOver = false;
    }
    /**
     * Démarre la boucle principale de simulation jusqu'à ce que la partie soit terminée.
     */
    public void startSimulation() {
        Scanner scanner = new Scanner(System.in);
        
        while (!gameOver){
            this.currentRound++;
            this.remainingActions = actionsPerRound;
            System.out.println("\n ==== Tour" + this.currentRound + " ====");
            runAutomaticEvent();
            checkGameOverConditions();
            if (gameOver) {
                break;
            }
            
            this.village.showPopulationInAllBuildings();
            this.village.showPresentVillagePopulation();

            runPlayerTurn(scanner);


            checkGameOverConditions();
        }
        scanner.close();
        System.out.println("Fin de la simulation au tour " + this.currentRound + ". Merci d'avoir joué !");
    }
    /**
     * Affiche chaque ligne de journal produite par un gestionnaire d'événements.
     *
     * @param logs liste de messages d'événements à afficher
     */
    private void eventLogs(List<String> logs) {
        for (String log : logs) {
            System.out.println(log);
        }
    }
    /**
     * Exécute les événements automatiques du tour : activités des bâtiments, événements aléatoires,
     * rencontres entre personnages et réapprovisionnement des réserves.
     */
    private void runAutomaticEvent() {
        System.out.println("\nÉvénements du tour " + this.currentRound + " :");

        runBuildingActivities();

        List<String> characterLogs = characterEvent.processRandomEvents(village.getAllCharacters(), CHARACTER_EVENT_ODD);
        List<String> buildingLogs = buildingEvent.processRandomEvents(village.getCurrentBuildings(), BUILDING_EVENT_ODD);

        List<Storehouse> storehouses = new ArrayList<>();
        for (Building building : village.getCurrentBuildings()) {
            if (building instanceof Storehouse) {
                storehouses.add((Storehouse) building);
            }
        }

        for (Building building : village.getCurrentBuildings()) {
            EncounterResult result = encounterManager.resolveEncounters(building.getCharacters(), ENCOUNTER_EVENT_ODD, false);
            for (Character character : result.devouredCharacters()) {
                System.out.println(character.getName() + " a été dévoré !");
                Building buildingOfCharacter = village.getBuildingOfCharacter(character);
                if (buildingOfCharacter != null) {
                    buildingOfCharacter.remove(character);
                }
            }
        }
        List<String> reserveLogs = reserveEvent.processRandomEvents(storehouses, RESERVE_EVENT_ODD);
        eventLogs(characterLogs);
        eventLogs(buildingLogs);
        eventLogs(reserveLogs);
    }
    /**
     * Déclenche les comportements périodiques des bâtiments selon leurs interfaces de fonction.
     */
    private void runBuildingActivities(){
        for (Building building : village.getCurrentBuildings()) {
            if (building instanceof WorkPlace) {
                ((WorkPlace) building).work();
            } 
            if (building instanceof EntertainmentPlace) {
                ((EntertainmentPlace) building).entertain();
            }
            if (building instanceof RestPlace) {
                ((RestPlace) building).rest();
            }
        }
    }
    /**
     * Gère le tour interactif du joueur en console (examen, entretien, déplacement ou fin de tour).
     *
     * @param scanner lecteur d'entrée standard utilisé pour saisir les choix du joueur
     */
    private void runPlayerTurn(Scanner scanner) {
        while(this.remainingActions > 0 && !gameOver) {
            System.out.println("\n === Tour Père Noël (" + this.remainingActions + " actions restantes)" + " Nombre de round : " + this.currentRound + " ===");
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Entretenir un bâtiment (sale ET vide)");
            System.out.println("3. Déplacer un personnage");
            System.out.println("0. Terminer le tour");
            System.out.print("\nChoix : ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                for (int i = 0; i < this.village.getCurrentBuildings().size(); i++) {
                    
                     System.out.println((i + 1) + ". " + this.village.getCurrentBuildings().get(i).getClass().getSimpleName());
                }
            
                System.out.print("\nChoisissez un bâtiment à examiner : ");

                int buildingChoice = scanner.nextInt();
                if (buildingChoice < 1 || buildingChoice > this.village.getCurrentBuildings().size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }
                Building selectedBuilding = this.village.getCurrentBuildings().get(buildingChoice - 1);
                selectedBuilding.display();
                if (selectedBuilding instanceof ClockTower) {
                    System.out.println("Magie totale du village : " + this.village.getTotalMagic());
                }
                this.remainingActions--;
            } 
            
            else if (choice == 2) {
                for (int i = 0; i < this.village.getCurrentBuildings().size(); i++) {
                    System.out.println((i + 1) + ". " + this.village.getCurrentBuildings().get(i).getClass().getSimpleName());
                }
                System.out.print("\nChoisissez un bâtiment à entretenir : ");
                int buildingChoice = scanner.nextInt();
                if (buildingChoice < 1 || buildingChoice > this.village.getCurrentBuildings().size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }
                Building selectedBuilding = this.village.getCurrentBuildings().get(buildingChoice - 1);
                if (selectedBuilding.isDirty() && selectedBuilding.isEmpty()) {
                    selectedBuilding.maintain();
                    System.out.println(selectedBuilding.getClass().getSimpleName() + " a été entretenu.");
                } else {
                    System.out.println("Le bâtiment doit être sale ET vide pour être entretenu.");
                }
                this.remainingActions--;
            } 
            else if (choice == 3) {
                List<Character> characters = village.getAllCharacters();
                for (int i = 0; i < characters.size(); i++) {
                    System.out.println((i + 1) + ". " + characters.get(i).getName() + " (" + characters.get(i).getClass().getSimpleName() + ")" + " dans " + village.getBuildingOfCharacter(characters.get(i)).getClass().getSimpleName());
                }
                System.out.print("\nEntrez le numéro du personnage à déplacer : ");
                int characterChoice = scanner.nextInt();
                if (characterChoice < 1 || characterChoice > characters.size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }

                Character selectedCharacter = characters.get(characterChoice - 1);

                for (int i = 0; i < this.village.getCurrentBuildings().size(); i++) {
                    
                     System.out.println((i + 1) + ". " + this.village.getCurrentBuildings().get(i).getClass().getSimpleName());
                }
            
                System.out.print("\nChoisissez un bâtiment de destination : ");
                int buildingChoice = scanner.nextInt();
                if (buildingChoice < 1 || buildingChoice > this.village.getCurrentBuildings().size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }

                village.transferCharacter(selectedCharacter, village.getCurrentBuildings().get(buildingChoice - 1));
                this.remainingActions--;
            } else if (choice == 291081) {
                System.out.println("cheat code Nevot : instant win");
                this.gameOver = true;
            }
            else {
                System.out.println("Choix invalide. Veuillez réessayer.");
                continue;
            }
        }
    }
    /**
     * Vérifie si la magie totale du village dépasse le seuil de victoire ou passe sous le seuil de défaite.
     */
    private void checkGameOverConditions() {
        int totalMagic = village.getTotalMagic();
        if (totalMagic > WIN_THRESHOLD) {
            this.gameOver = true;
            System.out.println("La magie a atteint " + WIN_THRESHOLD + " ! Le pere noel lance sa tournée hohohoooooooooooooooooooooooooo");
        } else if (totalMagic < LOSE_THRESHOLD) {
            this.gameOver = true;
            System.out.println("La magie a atteint " + LOSE_THRESHOLD + " ! Le pere noel ne veut plus jamais vous revoir (noel est annulé à cause de vous)");
        }
    }
}
