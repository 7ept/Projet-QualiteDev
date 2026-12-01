package com.santavillage.character;

public class VisitingChild extends Character implements Entertainer {

    public VisitingChild(String name , Gender gender , int age , int magicBar) {
        super(name , gender , age , magicBar);
    }

    @Override
    public int updateMagicBar(int k) {
        return super.updateMagicBar(2*k); 
    }

    @Override
    public String entertain() {
        this.magicBar = updateMagicBar(7);
        String str = this.name + " est entrain de s'amuser ! youpi";
        System.out.println(str);
        return str;
    }

}