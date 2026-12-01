package com.santavillage.character;

public class ChristmasFairy extends Character implements Worker {

    public ChristmasFairy(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }

    public String work() {
        this.hunger = Math.min(0, this.hunger - 5);
        this.fatigue = Math.min(0, this.fatigue - 3);
        String str = this.name + " est entrain de vendre de la poudre magique de fée.";
        System.out.println(str);
        return str;
    }
}