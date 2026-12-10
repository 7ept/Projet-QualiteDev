package com.santavillage.character;
/**
 * Bonhomme de neige vivant capable de produire une zone de neige.
 */
public class LivingSnowman extends Creature implements FantasticBeing{
    /**
     * Crée un bonhomme de neige vivant.
     *
     * @param name nom du bonhomme de neige
     * @param gender genre
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public LivingSnowman(String name , Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    /**
     * Crée une zone de neige et augmente la barre de magie.
     *
     * @return message d'action fantastique
     */
    @Override
    public String beFantastic() {
        updateMagicBar(22);
        String str = this.name + " fais une zone de neige !";
        return str;
    }
}
