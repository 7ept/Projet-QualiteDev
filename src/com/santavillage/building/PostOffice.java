package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.PostalElf;

public class PostOffice extends Building implements WorkPlace {

    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character.getClass() == PostalElf.class;
    }

    @Override
    public void work() {
        System.out.println(getCharacters().size() + " elfes trient le courrier.");
    }
}
