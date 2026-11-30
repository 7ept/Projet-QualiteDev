package com.santavillage.food;

public enum FoodType {
    BISCUITS(15),
    HOT_CHOCOLATE(20),
    MARSHMALLOWS(10),
    OATMEAL(25),
    CANDIES(12);

    private final int nutritionalValue;

    FoodType(int nutritionalValue){
        this.nutritionalValue = nutritionalValue;
    }

    public int getNutritionalValue(){
        return nutritionalValue;
    }
}