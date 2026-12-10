package com.santavillage.character;

/**
 * Classe abstraite représentant une créature.
 */
public abstract class Creature extends Character {

    /**
     * Crée une créature.
     *
     * @param name nom de la créature
     * @param gender genre de la créature
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    protected Creature(String name, Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    /**
     * @return true car c'est une créature
     */
    @Override
    public boolean isCreature(){
        return true;
    }
}