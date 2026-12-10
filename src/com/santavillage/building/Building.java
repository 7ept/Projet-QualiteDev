package com.santavillage.building;

import com.santavillage.character.Character;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * Représente un lieu du village.
 */
public abstract class Building {
    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private final List<Character> characters = new ArrayList<>();

    /**
     * Crée un lieu.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    protected Building(double area, int capacity) {
        this.area = area;
        this.capacity = capacity;
        this.cleanliness = Cleanliness.GOOD;
    }

    /**
     * @return la superficie
     */
    public double getArea() {
        return area;
    }
    /**
     * @return le niveau de propreté
     */
    public Cleanliness getCleanliness() {
        return cleanliness;
    }
    /**
     * @return la capacité max
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Vérifie si le personnage peut entrer.
     *
     * @param character le personnage
     * @return true si autorisé
     */
    protected abstract boolean canAdmit(Character character);

    /**
     * Action exécutée après l'admission d'un personnage.
     *
     * @param character le personnage admis
     */
    protected void onAdmitted(Character character) { }


    /**
     * @return true si le bâtiment est ouvert
     */
    public boolean isOpen() { return false; }

    /**
     * Fait entrer un personnage si possible.
     *
     * @param character le personnage à admettre
     * @return true si admis
     */
    public final boolean admit(Character character) {
        if (characters.size() >= capacity) return false;
        if (!canAdmit(character)) return false;
        characters.add(character);
        onAdmitted(character);
        return true;
    }

    /**
     * Retire un personnage du bâtiment.
     *
     * @param character le personnage à retirer
     * @return true s'il était présent
     */
    public boolean remove(Character character) {
        return characters.remove(character);
    }
    /**
     * @return true si vide
     */
    public boolean isEmpty() { return characters.isEmpty(); }

    /**
     * @return true si la propreté est BAD
     */
    public boolean isDirty() { return cleanliness == Cleanliness.BAD; }

    /**
     * Nettoie le bâtiment s'il est sale et vide.
     *
     * @return true si nettoyé
     */
    public boolean maintain() {
        if (!isDirty() || !isEmpty()) return false;
        cleanliness = Cleanliness.GOOD;
        return true;
    }
    /**
     * Passe la propreté à BAD.
     */
    public void makeDirty() {
        cleanliness = Cleanliness.BAD;
    }

    /**
     * Dégrade d'un cran la propreté du bâtiment.
     */
    protected void degradeCleanliness() {
        if (cleanliness == Cleanliness.GOOD) {
            cleanliness = Cleanliness.FAIR;
        } else if (cleanliness == Cleanliness.FAIR) {
            cleanliness = Cleanliness.BAD;
        }
    }
    /**
     * Affiche l'état du bâtiment et des personnages présents.
     */
    public void display() {
        System.out.println(getClass().getSimpleName()
                + " | superficie : " + getArea() + " m²"
                + " | capacité : " + getCapacity()
                + " | ouvert : " + isOpen()
                + " | propreté : " + getCleanliness()
                + " | présents : " + characters.size());
        for (Character c : characters) {
            System.out.println("  - " + c.getName()
                    + " [" + c.getClass().getSimpleName()
                    + ", " + c.getGender()
                    + ", âge : " + c.getAge()
                    + ", faim : " + c.getHunger()
                    + ", fatigue : " + c.getFatigue()
                    + ", magie : " + c.getMagicBar() + "]");
        }
    }
    /**
     * @return la liste non modifiable des personnages présents
     */
    public List<Character> getCharacters() {
        return Collections.unmodifiableList(characters);
    }
}