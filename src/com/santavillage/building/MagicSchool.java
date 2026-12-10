package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.FantasticBeing;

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
        for(Character character : this.getCharacters()) {
            if (character instanceof FantasticBeing) {
                FantasticBeing fantasticBeing = (FantasticBeing) character;
                String fantasticmsg = fantasticBeing.beFantastic();
                System.out.println(fantasticmsg);
            }
        }
    }
}
