package com.santavillage.character;

public class PostalElf extends Character implements Worker {

    public PostalElf(String name , Gender gender , int age , int magicBar){
        super(name , gender , age , magicBar);
    }

    @Override
    public String work() {
        updateMagicBar(20);
        this.hunger = Math.min(100, this.hunger + 5);
        this.fatigue = Math.min(100, this.fatigue + 3);
        String str = this.name + " livre le courrier !";
        System.out.println(str);
        return str;
    }
}
