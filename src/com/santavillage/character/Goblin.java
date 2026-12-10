package com.santavillage.character;

public class Goblin extends Humanoid implements Entertainer , Worker , FantasticBeing{

    public Goblin(String name , Gender gender , int age , int magicBar) {
        super(name , gender , age , magicBar);
    }

    @Override
    public String entertain() {
        updateMagicBar(7);
        String str = this.name + " est entrain de se divertir ! hihihi";
        return str;
    }

    @Override
    public String work() {
        updateMagicBar(15);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " est entrain de fabriquer des cadeaux.";
        return str;
    }

    @Override
    public String beFantastic() {
        updateMagicBar(9);
        String str = this.name + " fais sa danse de lutin";
        return str;
    }
}