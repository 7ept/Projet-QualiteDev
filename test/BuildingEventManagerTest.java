package test;

import com.santavillage.batiment.Building;
import com.santavillage.event.BuildingEventManager;
import com.santavillage.batiment.Cleanliness;
import com.santavillage.character.Character;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class BuildingEventManagerTest {

    private static class TestBuilding extends Building {
        TestBuilding() { super(50.0, 5); }
        @Override protected boolean canAdmit(Character c) { return true; }
    }

    @Test
    void testDefaultAndZeroProbability() {
        Building b = new TestBuilding();
        BuildingEventManager manager = new BuildingEventManager();

        assertEquals(Cleanliness.GOOD, manager.getBuildingState(b));
        assertTrue(manager.processRandomEvents(List.of(b), 0.0).isEmpty());
    }

    @Test
    void testDegradeAndDirty() {
        Building b = new TestBuilding();
        BuildingEventManager manager = new BuildingEventManager(new Random(0));

        List<String> logs = manager.processRandomEvents(List.of(b), 1.0);
        assertEquals(1, logs.size());
        assertTrue(b.isDirty());
    }

    @Test
    void testInvalidInputs() {
        BuildingEventManager manager = new BuildingEventManager();
        assertThrows(IllegalArgumentException.class, () -> manager.processRandomEvents(List.of(), -1.0));
        assertThrows(NullPointerException.class, () -> manager.processRandomEvents(null, 0.5));
    }
}