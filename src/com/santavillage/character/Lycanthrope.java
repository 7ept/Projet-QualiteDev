package com.santavillage.character;

public class Lycanthrope extends Character implements FantasticBeing{
    public Lycanthrope(String name , Gender gender , int age , int magicBar) {
        super(name , gender , age , magicBar);
    }

    @Override
    public String beFantastic() {
        updateMagicBar(21);
        String str = this.name + " hurle de toutes ses forces !";
        System.out.println(str);
        return str;
    }
}
