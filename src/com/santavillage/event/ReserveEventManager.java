package com.santavillage.event;
import com.santavillage.batiment.Storehouse;
import com.santavillage.food.FoodType;
import java.util.Random;

public class ReserveEventManager extends AbstractEventManager<Storehouse, Integer> {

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
    protected String applyRandomEffect(Storehouse reserve) {
        FoodType[] types = FoodType.values();
        FoodType chosenType = types[random.nextInt(types.length)];
        int bonusAmount = 10 + random.nextInt(21);
        
        if (reserve.store(chosenType, bonusAmount)) {
            currentStates.put(reserve, bonusAmount);
            return "réserve : +" + bonusAmount + " " + chosenType;
        }
        return "réserve pleine pour " + chosenType;
    }
}