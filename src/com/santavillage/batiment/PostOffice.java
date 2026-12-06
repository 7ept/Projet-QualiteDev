package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.character.PostalElf;

public class PostOffice extends Building {

    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character instanceof PostalElf; // elfes postiers uniquement
    }

    public void work() {
        System.out.println(getCharacters().size() + " elfes trient le courrier.");
    }
}
