package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.PostalElves;

public class PostOffice extends Building {

    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character instanceof PostalElves;
    }


    public void work() {
        System.out.println(getCharacters().size() + " elfes trient le courrier.");
    }
}
