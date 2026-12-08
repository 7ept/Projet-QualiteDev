package com.santavillage.character;

public enum AgeCategory {
    YOUNG(17),
    ADULT(25), 
    OLD(40);

    private final int ageCatNb;

    AgeCategory(int ageCatNb){
        this.ageCatNb = ageCatNb;
    }

    public int getAgeCatNb(){
        return ageCatNb;
    }
}