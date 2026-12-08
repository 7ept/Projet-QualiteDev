package com.santavillage.character;

public abstract class Creature extends Character {
    protected Creature(String name, Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    @Override
    public boolean isCreature(){
        return true;
    }
}