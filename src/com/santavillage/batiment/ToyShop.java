package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.Humanoid;

public class ToyShop extends Building {

    public ToyShop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character instanceof Humanoid; // interdit aux créatures
    }


    public void entertain() {
        System.out.println(getCharacters().size() + " personnages se divertissent.");
    }
}

