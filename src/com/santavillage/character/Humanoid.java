package com.santavillage.character;

public abstract class Humanoid extends Character {
    protected Humanoid(String name, Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    @Override
    public boolean isHumanoid(){
        return true;
    }
}