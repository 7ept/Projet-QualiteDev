package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.Humanoid;

public class ToyShop extends Building implements EntertainmentPlace{

    public ToyShop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character.isHumanoid();
    }

    @Override
    public void entertain() {
        System.out.println(getCharacters().size() + " personnages se divertissent.");
    }
}
