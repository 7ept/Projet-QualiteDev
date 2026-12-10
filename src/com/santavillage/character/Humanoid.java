package com.santavillage.character;

/**
 * Classe abstraite représentant un humanoïde.
 */
public abstract class Humanoid extends Character {
    /**
     * Crée un humanoïde.
     *
     * @param name nom de l'humanoïde
     * @param gender genre de l'humanoïde
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    protected Humanoid(String name, Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }
    /**
     * @return true car c'est un humanoïde
     */
    @Override
    public boolean isHumanoid(){
        return true;
    }
}