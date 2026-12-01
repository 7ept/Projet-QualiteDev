package com.santavillage.character;

public class ChristmasFairy extends Character implements Worker , FantasticBeing {

    public ChristmasFairy(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }

    public String work() {
        this.hunger = Math.max(100, this.hunger + 5);
        this.fatigue = Math.max(100, this.fatigue + 3);
        String str = this.name + " est entrain de vendre de la poudre magique de fée.";
        System.out.println(str);
        return str;
    }

    @Override
    public String beFantastic() {
        String str = this.name + " fais sa danse de lutin";
        System.out.println(str);
        return str;
    }
}