package com.santavillage.batiment;

import com.santavillage.character.Character;

public class Playground extends Building {

    public Playground(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean isOpen() { return true; }

    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }


    @Override
    protected void onAdmitted(Character character) {
        degradeCleanliness();
    }


    public void entertain() {
        System.out.println(getCharacters().size() + " personnages jouent.");
    }

}
