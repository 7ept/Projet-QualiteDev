package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.ChristmasFairies;
import com.santavillage.character.Goblin;

public class Workshop extends Building {

    public Workshop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character instanceof Goblin || character instanceof ChristmasFairies;
    }


    public void work() {
        System.out.println(getCharacters().size() + " personnages fabriquent des jouets.");
    }
}
