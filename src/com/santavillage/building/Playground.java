package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Entertainer;
import com.santavillage.character.FantasticBeing;

public class Playground extends Building implements EntertainmentPlace{

    public Playground(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean isOpen() { return true; }

    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }

    @Override
    protected void onAdmitted(Character character) {
        degradeCleanliness();
    }

    @Override
    public void entertain() {
        for(Character character : this.getCharacters()) {
            if (character instanceof Entertainer) {
                Entertainer entertainer = (Entertainer) character;
                String entertainMsg = entertainer.entertain();
                System.out.println(entertainMsg);
            }
            if (character instanceof FantasticBeing) {
                FantasticBeing fantasticBeing = (FantasticBeing) character;
                String fantasticMsg = fantasticBeing.beFantastic();
                System.out.println(fantasticMsg);
            }
        }
    }
}