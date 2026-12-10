package com.santavillage.building;

import com.santavillage.character.Character;

public class MagicSchool extends Building implements EntertainmentPlace{

    public MagicSchool(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }


    @Override
    public void entertain() {
        System.out.println(getCharacters().size() +" élèves qui apprennent à se comporter en créatures fantastiques.");
    }
}
