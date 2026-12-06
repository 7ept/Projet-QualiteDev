package com.santavillage.event;

import com.santavillage.food.FoodReserve;
import com.santavillage.food.FoodType;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class ReserveEventManagerTest {

    @Test
    void testDefaultAndZeroProbability() {
        FoodReserve reserve = new FoodReserve("Entrepôt Nord");
        ReserveEventManager manager = new ReserveEventManager();

        assertEquals(0, manager.getState(reserve));
        assertTrue(manager.processRandomEvents(List.of(reserve), 0.0).isEmpty());
    }

    @Test
    void testRandomRestockIncreasesFood() {
        FoodReserve reserve = new FoodReserve("Entrepôt Nord");
        ReserveEventManager manager = new ReserveEventManager(new Random(0));

        List<String> logs = manager.processRandomEvents(List.of(reserve), 1.0);
        int bonusAdded = manager.getState(reserve);

        assertEquals(1, logs.size());
        assertTrue(bonusAdded >= 10 && bonusAdded <= 30);

        int totalStock = 0;
        for (FoodType type : FoodType.values()) {
            totalStock += reserve.getQuantity(type);
        }
        assertEquals(bonusAdded, totalStock);
    }

    @Test
    void testInvalidInputs() {
        ReserveEventManager manager = new ReserveEventManager();
        assertThrows(IllegalArgumentException.class, () -> manager.processRandomEvents(List.of(), 1.5));
        assertThrows(NullPointerException.class, () -> manager.processRandomEvents(null, 0.5));
    }
}