package com.santavillage.building;

import com.santavillage.food.FoodType;

import java.util.EnumMap;
import java.util.Map;

/**
 * Réserve de stockage de nourriture avec plafond par type.
 */
public class Storehouse extends UnoccupiableBuilding {

    private final int limitPerType;
    private final Map<FoodType, Integer> stock = new EnumMap<>(FoodType.class);

    /**
     * Crée une réserve.
     *
     * @param area superficie en m²
     * @param limitPerType quantité max par type de nourriture
     */
    public Storehouse(double area, int limitPerType) {
        super(area);
        this.limitPerType = limitPerType;
    }
    /**
     * Retourne la quantité stockée pour un type donné.
     *
     * @param food type de nourriture
     * @return quantité disponible
     */
        public int quantity(FoodType food) {
        return stock.getOrDefault(food, 0);
    }

    /**
     * Ajoute une quantité au stock si le plafond n'est pas dépassé.
     *
     * @param food type de nourriture
     * @param amount quantité à ajouter
     * @return true si ajouté
     */
    public boolean store(FoodType food, int amount) {
        if (amount <= 0) return false;
        int total = quantity(food) + amount;
        if (total > limitPerType) return false;
        stock.put(food, total);
        return true;
    }

    /**
     * Retire une quantité du stock si disponible.
     *
     * @param food type de nourriture
     * @param amount quantité à retirer
     * @return true si retiré
     */
    public boolean withdraw(FoodType food, int amount) {
        if (amount <= 0 || quantity(food) < amount) return false;
        stock.put(food, quantity(food) - amount);
        return true;
    }

    /**
     * @return false car une réserve n'est pas entretenue ainsi
     */
    @Override
    public boolean maintain() {
        return false;
    }
    
    /**
     * Affiche les infos de la réserve et l'état du stock.
     */
    @Override
    public void display() {
        super.display();
        System.out.println("  Stock (plafond " + limitPerType + " par type) :");
        for (FoodType food : FoodType.values()) {
            System.out.println("  - " + food + " : " + quantity(food));
        }
    }
}
