package com.santavillage.batiment;

import com.santavillage.character.Character;
import com.santavillage.food.FoodType;

public class Confectionery extends Building {

    public Confectionery(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return true; // tous les personnages peuvent se restaurer
    }

    public void eat(FoodType food) {
        for (Character character : getCharacters()) {
            character.eat(food);
        }
    }
}
