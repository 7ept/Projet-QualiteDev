package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.ChristmasFairy;
import com.santavillage.character.Goblin;

public class Workshop extends Building implements WorkPlace {

    public Workshop(double area, int capacity) {
        super(80.0, 10);
    }

    protected boolean canAdmit(Character character) {
        return character.getClass() == Goblin.class || character.getClass() == ChristmasFairy.class;
    }

    @Override
    public void work() {
        System.out.println(getCharacters().size() + " personnages fabriquent des jouets.");
    }
}
