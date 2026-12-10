package com.santavillage.character;

/**
 * Esprit du Nord capable d'accomplir une action fantastique.
 */
public class NorthernSpirit extends Creature implements FantasticBeing {
    /**
     * Crée un esprit du Nord.
     *
     * @param name nom de l'esprit
     * @param gender genre
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public NorthernSpirit(String name , Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }
    /**
     * Fait vagabonder l'esprit et augmente sa barre de magie.
     *
     * @return message d'action fantastique
     */
    @Override
    public String beFantastic() {
        updateMagicBar(17);
        String str = this.name + " est entrain de vagabonder !";
        return str;
    }
}
