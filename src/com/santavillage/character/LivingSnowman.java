package com.santavillage.character;

public class LivingSnowman extends Character implements FantasticBeing{
    public LivingSnowman(String name , Gender gender , int age , int magicBar){
        super(name, gender, age, magicBar);
    }

    @Override
    public String beFantastic() {
        updateMagicBar(22);
        String str = this.name + " fais une zone de neige !";
        System.out.println(str);
        return str;
    }
}
