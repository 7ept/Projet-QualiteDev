package com.santavillage.batiment;

import com.santavillage.character.Character;

public class MagicSchool extends Building{

    public MagicSchool(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }


    public void study() {
        System.out.println(getCharacters().size() +" élèves qui apprennent à se comporter en créatures fantastiques.");
    }
}
