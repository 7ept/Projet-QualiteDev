package com.santavillage.character;

public class ChristmasFairy extends Humanoid implements Worker , FantasticBeing {

    public ChristmasFairy(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }

    public String work() {
        updateMagicBar(12);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " est entrain de vendre de la poudre magique de fée.";
        return str;
    }

    @Override
    public String beFantastic() {
        updateMagicBar(20);
        String str = this.name + " fais des paillettes !";
        return str;
    }
}