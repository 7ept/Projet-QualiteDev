package com.santavillage.character;

public enum AgeCategory {
    YOUNG(17),
    ADULT(25), 
    OLD(40);

    private final int ageCategoryValue;

    AgeCategory(int ageCategoryValue){
        this.ageCategoryValue = ageCategoryValue;
    }

    public int getAgeCategoryValue(){
        return ageCategoryValue;
    }
}