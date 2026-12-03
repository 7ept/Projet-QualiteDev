package com.santavillage.batiment;

import com.santavillage.character.Character;


public abstract class UnoccupiableBuilding extends Building {

    protected UnoccupiableBuilding(double area) {
        super(area, 0);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return false;
    }
}
