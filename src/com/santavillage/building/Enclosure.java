package com.santavillage.building;

import com.santavillage.character.Character;

public class Enclosure extends Building implements RestPlace {


    public Enclosure(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {

        if (!(character.isCreature())) return false;

        if (!getCharacters().isEmpty()) {
            return getCharacters().get(0).getClass() == character.getClass();
        }
        return true;
    }

    @Override
    public void rest() {
        for (Character character : getCharacters()) {
            String restMsg = character.goesToRest(true);
            System.out.println(restMsg);
        }
    }
}
