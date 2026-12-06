package com.santavillage.event;

import com.santavillage.food.FoodReserve;
import com.santavillage.food.FoodType;
import java.util.Random;

public class ReserveEventManager extends AbstractEventManager<FoodReserve, Integer> {

    public ReserveEventManager() {
        super();
    }

    public ReserveEventManager(Random random) {
        super(random);
    }

    @Override
    protected Integer getDefaultState() {
        return 0;
    }

    @Override
    protected String applyRandomEffect(FoodReserve reserve) {
        FoodType[] types = FoodType.values();
        FoodType chosenType = types[random.nextInt(types.length)];
        int bonusAmount = 10 + random.nextInt(21);

        reserve.addFood(chosenType, bonusAmount);
        currentStates.put(reserve, bonusAmount);

        return "réserve " + reserve.getName() + "+" + bonusAmount + " " + chosenType;
    }
}