package com.santavillage.character;
/**
 * Lutin humanoïde capable de divertir, travailler et faire des démonstrations fantastiques.
 */
public class Goblin extends Humanoid implements Entertainer , Worker , FantasticBeing{
    /**
     * Crée un lutin.
     *
     * @param name nom du lutin
     * @param gender genre du lutin
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public Goblin(String name , Gender gender , int age , int magicBar) {
        super(name , gender , age , magicBar);
    }
    /**
     * Divertit et augmente légèrement la barre de magie.
     *
     * @return message de divertissement
     */
    @Override
    public String entertain() {
        updateMagicBar(7);
        String str = this.name + " est entrain de se divertir ! hihihi";
        return str;
    }
    /**
     * Fabrique des cadeaux en augmentant la magie, la faim et la fatigue.
     *
     * @return message d'action de travail
     */
    @Override
    public String work() {
        updateMagicBar(15);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " est entrain de fabriquer des cadeaux.";
        return str;
    }
    /**
     * Exécute une danse de lutin et augmente la barre de magie.
     *
     * @return message d'action fantastique
     */
    @Override
    public String beFantastic() {
        updateMagicBar(9);
        String str = this.name + " fais sa danse de lutin";
        return str;
    }
}