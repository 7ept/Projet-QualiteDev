package com.santavillage.character;
/**
 * Renne représentant une créature du village.
 */
public class Reindeer extends Creature {
    /**
     * Crée un renne.
     *
     * @param name nom du renne
     * @param gender genre du renne
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public Reindeer(String name , Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }
}
