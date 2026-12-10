package com.santavillage.building;

import com.santavillage.character.Character;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Tour de l'horloge du village (singleton).
 */
public class ClockTower extends UnoccupiableBuilding {

    private static final ClockTower INSTANCE = new ClockTower();

    private ClockTower() {
        super(15.0);
    }
    /**
     * @return l'instance unique de la tour
     */
    public static ClockTower getInstance() {
        return INSTANCE;
    }

    /**
     * Calcule la magie totale des personnages présents dans les bâtiments.
     *
     * @param buildings liste des bâtiments
     * @return somme de la magie
     */
    public int computeTotalMagic(List<Building> buildings) {
        int total = 0;
        for (Building building : buildings) {
            for (Character character : building.getCharacters()) {
                total += character.getMagicBar();
            }
        }
        return total;
    }
    /**
     * @return l'heure actuelle au format HH:mm:ss
     */
    public String getTime() {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
    /**
     * Affiche les infos de la tour et l'heure actuelle.
     */
    @Override
    public void display() {
        super.display();
        System.out.println("  Il est " + getTime());
    }
}