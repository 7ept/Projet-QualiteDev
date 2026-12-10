package com.santavillage.building;

import com.santavillage.character.Character;

/**
 * Enclos de repos réservé aux créatures de même type.
 */
public class Enclosure extends Building implements RestPlace {

    /**
     * Crée un enclos.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public Enclosure(double area, int capacity) {
        super(area, capacity);
    }
    /**
     * Autorise uniquement les créatures de même classe que les occupants présents.
     *
     * @param character le personnage
     * @return true si admis
     */
    @Override
    protected boolean canAdmit(Character character) {

        if (!(character.isCreature())) return false;

        if (!getCharacters().isEmpty()) {
            return getCharacters().get(0).getClass() == character.getClass();
        }
        return true;
    }   
    /**
     * Fait reposer tous les personnages présents.
     */
    @Override
    public void rest() {
        for (Character character : getCharacters()) {
            String restMsg = character.goesToRest(true);
            System.out.println(restMsg);
        }
    }
}
