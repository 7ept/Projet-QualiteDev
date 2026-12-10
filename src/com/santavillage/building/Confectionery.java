package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.food.FoodType;

/**
 * Confiserie où les personnages présents peuvent manger.
 */
public class Confectionery extends Building {

    /**
     * Crée une confiserie.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public Confectionery(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * Autorise tout personnage à entrer.
     *
     * @param character le personnage
     * @return true
     */
    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }

    /**
     * Fait manger la nourriture donnée à tous les personnages présents.
     *
     * @param food type de nourriture
     */
    public void eat(FoodType food) {
        for (Character character : getCharacters()) {
            character.eat(food);
        }
    }
}
