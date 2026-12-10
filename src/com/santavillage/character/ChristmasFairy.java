package com.santavillage.character;
/**
 * Fée de Noël humanoïde pouvant travailler et faire des démonstrations magiques.
*/
public class ChristmasFairy extends Humanoid implements Worker , FantasticBeing {

    /**
     * Crée une fée de Noël.
     *
     * @param name nom de la fée
     * @param gender genre de la fée
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public ChristmasFairy(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }
    /**
     * Fait travailler la fée en augmentant sa magie, sa faim et sa fatigue.
     *
     * @return message d'action de travail
     */
    public String work() {
        updateMagicBar(12);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " est entrain de vendre de la poudre magique de fée.";
        return str;
    }
    /**
     * Fait briller des paillettes et augmente la barre de magie.
     *
     * @return message d'action fantastique
     */
    @Override
    public String beFantastic() {
        updateMagicBar(20);
        String str = this.name + " fais des paillettes !";
        return str;
    }
}