package com.santavillage.batiment;

import com.santavillage.character.Character;

public class MagicSchool extends Building {

    public MagicSchool(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }

}
