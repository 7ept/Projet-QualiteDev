package com.santavillage.character;
    /**
    * Lutin facteur humanoïde chargé de la livraison du courrier.
    */
public class PostalElf extends Humanoid implements Worker {
    /**
     * Crée un lutin facteur.
     *
     * @param name nom du lutin
     * @param gender genre du lutin
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public PostalElf(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }
    /**
     * Livre le courrier en augmentant la magie, la faim et la fatigue.
     *
     * @return message d'action de travail
     */
    @Override
    public String work() {
        updateMagicBar(20);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " livre le courrier !";
        return str;
    }
}
