package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Entertainer;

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
        for(Character character : this.getCharacters()) {
            if (character instanceof Entertainer) {
                Entertainer entertainer = (Entertainer) character;
                String entertainMsg = entertainer.entertain();
                System.out.println(entertainMsg);
            }
        }
    }
}
