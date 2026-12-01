package com.santavillage.character;

public class NorthernSpirit extends Character implements FantasticBeing {
    public NorthernSpirit(String name , Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    @Override
    public String beFantastic() {
        updateMagicBar(17);
        String str = this.name + " est entrain de vagabonder !";
        System.out.println(str);
        return str;
    }
}
