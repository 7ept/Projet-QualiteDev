package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Gender;

public class DormitoryChalet extends Building implements RestPlace{

    public DormitoryChalet(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {

        if (!(character.isHumanoid())) return false;

        if (!getCharacters().isEmpty()) {
            Gender occupantsGender = getCharacters().get(0).getGender();
            return character.getGender() == occupantsGender;
        }
        return true;
    }

    @Override
    public void rest() {
        for (Character character : getCharacters()) {
            String restMsg = character.goesToRest(true);
            System.out.println(restMsg);
        }
    }
}
