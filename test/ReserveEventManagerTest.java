package test;
import com.santavillage.event.ReserveEventManager;
import com.santavillage.batiment.Storehouse;
import com.santavillage.food.FoodType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Random;



public class ReserveEventManagerTest {

    @Test
    void testDefaultAndZeroProbability() {
        Storehouse reserve = new Storehouse(100.0, 200);
        ReserveEventManager manager = new ReserveEventManager();

        assertEquals(0, manager.getState(reserve));
        assertTrue(manager.processRandomEvents(List.of(reserve), 0.0).isEmpty());
    }

    @Test
    void testRandomRestockIncreasesFood() {
        Storehouse reserve = new Storehouse(100.0, 200);
        ReserveEventManager manager = new ReserveEventManager(new Random(0));

        List<String> logs = manager.processRandomEvents(List.of(reserve), 1.0);
        int bonusAdded = manager.getState(reserve);

        assertEquals(1, logs.size());
        assertTrue(bonusAdded >= 10 && bonusAdded <= 30);

        int totalStock = 0;
        for (FoodType type : FoodType.values()) {
            totalStock += reserve.quantity(type);
        }
        assertEquals(bonusAdded, totalStock);
    }

    @Test
    void testInvalidInputs() {
        ReserveEventManager manager = new ReserveEventManager();
        assertThrows(IllegalArgumentException.class, () -> manager.processRandomEvents(List.of(), -0.1));
        assertThrows(IllegalArgumentException.class, () -> manager.processRandomEvents(List.of(), 1.5));
        assertThrows(NullPointerException.class, () -> manager.processRandomEvents(null, 0.5));
        assertThrows(NullPointerException.class, () -> manager.processRandomEvents(Arrays.asList((Storehouse) null), 0.5));
    }
}