package com.santavillage.food;
/**
 * Types de nourriture disponibles dans le village, chacun associé à une valeur nutritionnelle.
 */
public enum FoodType {
    
    /** Biscuits de valeur nutritionnelle 15. */
    BISCUITS(15),
    /** Chocolat chaud de valeur nutritionnelle 20. */
    HOT_CHOCOLATE(20),
    /** Chocolat chaud de valeur nutritionnelle 20. */
    /** marshmallow de valeur nutritionnelle 10. */
    MARSHMALLOWS(10),
    /** Flocons d'avoine de valeur nutritionnelle 25. */
    OATMEAL(25),
    
    /** Friandises de valeur nutritionnelle 12. */
    CANDIES(12);

    private final int nutritionalValue;

    FoodType(int nutritionalValue){
        this.nutritionalValue = nutritionalValue;
    }
    /**
     * @return valeur nutritionnelle associée à ce type de nourriture
     */
    public int getNutritionalValue(){
        return nutritionalValue;
    }
}