package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.Gender;
import com.santavillage.character.Humanoid;

public class DormitoryChalet extends Building {

    public DormitoryChalet(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {

        if (!(character instanceof Humanoid)) return false;

        if (!getCharacters().isEmpty()) {
            Gender occupantsGender = getCharacters().get(0).getGender();
            return character.getGender() == occupantsGender;
        }
        return true;
    }


    public void rest() {
        for (Character character : getCharacters()) {
            character.goesToRest(true);
        }
    }
}

