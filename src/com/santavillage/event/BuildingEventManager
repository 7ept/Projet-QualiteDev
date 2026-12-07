package com.santavillage.event;

import com.santavillage.batiment.Building;
import com.santavillage.batiment.Cleanliness;
import java.util.Random;

public class BuildingEventManager extends AbstractEventManager<Building, Cleanliness> {

    public BuildingEventManager() {
        super();
    }

    public BuildingEventManager(Random random) {
        super(random);
    }

    @Override
    protected Cleanliness getDefaultState() {
        return Cleanliness.GOOD;
    }

    @Override
    protected String applyRandomEffect(Building building) {
        int choice = random.nextInt(2);
        if (choice == 0) {
            building.degradeCleanliness();
        } else {
            building.makeDirty();
        }

        Cleanliness newState = building.getCleanliness();
        currentStates.put(building, newState);
        return "état " + building.getClass().getSimpleName() + " " + newState;
    }

    public Cleanliness getBuildingState(Building building) {
        return getState(building);
    }
}