package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.Creature;

public class Enclosure extends Building {

    private final boolean open;

    public Enclosure(double area, int capacity, boolean open) {
        super(area, capacity);
        this.open = open;
    }

    @Override
    public boolean isOpen() { return open; }

    @Override
    protected boolean canAdmit(Character character) {

        if (!(character instanceof Creature)) return false;


        if (!getCharacters().isEmpty()) {
            return getCharacters().get(0).getClass() == character.getClass();
        }
        return true;
    }


    public void rest() {
        for (Character character : getCharacters()) {
            character.goesToRest(true);
        }
    }
}

