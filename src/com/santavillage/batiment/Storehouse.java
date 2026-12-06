package com.santavillage.batiment;

import com.santavillage.food.FoodType;

import java.util.EnumMap;
import java.util.Map;

public class Storehouse extends UnoccupiableBuilding {

    private final int limitPerType;
    private final Map<FoodType, Integer> stock = new EnumMap<>(FoodType.class);

    public Storehouse(double area, int limitPerType) {
        super(area);
        this.limitPerType = limitPerType;
    }

    public int quantity(FoodType food) {
        return stock.getOrDefault(food, 0);
    }


    public boolean store(FoodType food, int amount) {
        if (amount <= 0) return false;
        int total = quantity(food) + amount;
        if (total > limitPerType) return false;
        stock.put(food, total);
        return true;
    }


    public boolean withdraw(FoodType food, int amount) {
        if (amount <= 0 || quantity(food) < amount) return false;
        stock.put(food, quantity(food) - amount);
        return true;
    }


    @Override
    public boolean maintain() {
        return false;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("  Stock (plafond " + limitPerType + " par type) :");
        for (FoodType food : FoodType.values()) {
            System.out.println("  - " + food + " : " + quantity(food));
        }
    }
}

