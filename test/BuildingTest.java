package test;

import com.santavillage.building.*;
import com.santavillage.character.*;
import com.santavillage.character.Character;
import com.santavillage.food.FoodType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {

    private static class TestBuilding extends Building {
        TestBuilding(double area, int capacity) {
            super(area, capacity);
        }

        @Override
        protected boolean canAdmit(Character character) {
            return true;
        }

        void degrade() {
            degradeCleanliness();
        }
    }

    @Test
    void testBuildingPropertiesAndInitialCleanliness() {
        TestBuilding building = new TestBuilding(120.5, 3);

        assertEquals(120.5, building.getArea());
        assertEquals(3, building.getCapacity());
        assertEquals(Cleanliness.GOOD, building.getCleanliness());
        assertTrue(building.isEmpty());
        assertFalse(building.isDirty());
        assertFalse(building.isOpen());
    }

    @Test
    void testAdmitRemoveAndCapacity() {
        TestBuilding building = new TestBuilding(50.0, 2);
        VisitingChild child = new VisitingChild("Tom", Gender.Male, 10, 100);
        Goblin goblin = new Goblin("Gob", Gender.Male, 30, 60);

        assertTrue(building.admit(child));
        assertTrue(building.admit(goblin));
        assertFalse(building.admit(new VisitingChild("Victor", Gender.Male, 8, 100)));
        assertEquals(List.of(child, goblin), building.getCharacters());

        assertTrue(building.remove(child));
        assertFalse(building.isEmpty());
        assertTrue(building.admit(new VisitingChild("Lucas", Gender.Male, 8, 100)));
        assertFalse(building.remove(new VisitingChild("Marie", Gender.Female, 8, 100)));
    }

    @Test
    void testCharactersListIsReadOnly() {
        TestBuilding building = new TestBuilding(50.0, 2);
        VisitingChild child = new VisitingChild("Tom", Gender.Male, 10, 100);
        building.admit(child);

        assertThrows(
                UnsupportedOperationException.class,
                () -> building.getCharacters().add(child)
        );
    }

    @Test
    void testCleanlinessDegradationAndMaintenance() {
        TestBuilding building = new TestBuilding(50.0, 2);
        VisitingChild child = new VisitingChild("Tom", Gender.Male, 10, 100);

        building.degrade();
        assertEquals(Cleanliness.FAIR, building.getCleanliness());
        building.degrade();
        assertEquals(Cleanliness.BAD, building.getCleanliness());
        assertTrue(building.isDirty());

        building.admit(child);
        assertFalse(building.maintain());
        assertTrue(building.isDirty());

        assertTrue(building.remove(child));
        assertTrue(building.maintain());
        assertEquals(Cleanliness.GOOD, building.getCleanliness());
        assertFalse(building.maintain());
    }

    @Test
    void testMakeDirtyAndMaintainAnEmptyBuilding() {
        TestBuilding building = new TestBuilding(50.0, 2);

        building.makeDirty();

        assertTrue(building.isDirty());
        assertTrue(building.maintain());
        assertFalse(building.isDirty());
    }

    @Test
    void testPlaygroundAdmissionAndCleanliness() {
        Playground playground = new Playground(100.0, 2);

        assertTrue(playground.isOpen());
        assertTrue(playground.admit(new Goblin("Gob", Gender.Male, 30, 60)));
        assertEquals(Cleanliness.FAIR, playground.getCleanliness());

        assertTrue(playground.admit(new VisitingChild("Tom", Gender.Male, 10, 100)));
        assertEquals(Cleanliness.BAD, playground.getCleanliness());
    }

    @Test
    void testToyShopOnlyAdmitsHumanoids() {
        ToyShop toyShop = new ToyShop(80.0, 2);

        assertTrue(toyShop.admit(new VisitingChild("Tom", Gender.Male, 10, 100)));
        assertFalse(toyShop.admit(new Goblin("Gob", Gender.Male, 30, 60)));
    }

    @Test
    void testDormitoryOnlySeparatesGenderGroups() {
        DormitoryChalet dormitory = new DormitoryChalet(100.0, 3);
        VisitingChild maleChild = new VisitingChild("Tom", Gender.Male, 12, 70);
        VisitingChild femaleChild = new VisitingChild("Anna", Gender.Female, 10, 50);

        assertTrue(dormitory.admit(maleChild));
        assertFalse(dormitory.admit(femaleChild));
        assertTrue(dormitory.admit(new VisitingChild("Jerry", Gender.Male, 12, 100)));
        assertEquals(2, dormitory.getCharacters().size());
        assertTrue(dormitory.getCharacters().stream()
                .allMatch(character -> character.getGender() == Gender.Male));

        DormitoryChalet femaleDormitory = new DormitoryChalet(100.0, 3);
        assertTrue(femaleDormitory.admit(femaleChild));
        assertFalse(femaleDormitory.admit(new VisitingChild("Jerry", Gender.Male, 12, 100)));
        assertEquals(List.of(femaleChild), femaleDormitory.getCharacters());

        dormitory.rest();
        assertTrue(maleChild.isSleepy());
    }

    @Test
    void testEnclosureSeparatesCreatureSpecies() {
        Enclosure enclosure = new Enclosure(100.0, 3);
        Goblin goblin = new Goblin("Gob", Gender.Male, 30, 60);
        LivingSnowman snowman = new LivingSnowman("Snowy", Gender.Male, 5, 50);

        assertTrue(enclosure.admit(goblin));
        assertFalse(enclosure.admit(snowman));
        assertTrue(enclosure.admit(new Goblin("Other Gob", Gender.Female, 20, 40)));

        enclosure.rest();
        assertTrue(goblin.isSleepy());
    }

    @Test
    void testWorkshopAndPostOfficeAdmissionRules() {
        Workshop workshop = new Workshop(80.0, 10);
        Goblin goblin = new Goblin("Gob", Gender.Male, 30, 60);
        ChristmasFairy fairy = new ChristmasFairy("Fee", Gender.Female, 20, 100);
        PostalElf elf = new PostalElf("Postich", Gender.Male, 25, 100);

        assertTrue(workshop.admit(goblin));
        assertTrue(workshop.admit(fairy));
        assertFalse(workshop.admit(elf));

        PostOffice postOffice = new PostOffice(50.0, 5);
        assertTrue(postOffice.admit(elf));
        assertFalse(postOffice.admit(goblin));
    }

    @Test
    void testStorehouseStockLimitAndWithdraw() {
        Storehouse storehouse = new Storehouse(40.0, 10);

        assertTrue(storehouse.store(FoodType.BISCUITS, 6));
        assertEquals(6, storehouse.quantity(FoodType.BISCUITS));
        assertFalse(storehouse.store(FoodType.BISCUITS, 5));
        assertTrue(storehouse.withdraw(FoodType.BISCUITS, 4));
        assertEquals(2, storehouse.quantity(FoodType.BISCUITS));
        assertFalse(storehouse.withdraw(FoodType.BISCUITS, 3));
        assertFalse(storehouse.store(FoodType.BISCUITS, 0));
        assertFalse(storehouse.maintain());
        assertFalse(storehouse.admit(new VisitingChild("Tom", Gender.Male, 10, 100)));
    }

    @Test
    void testClockTowerIsSingletonAndCanComputeMagic() {
        ClockTower clockTower = ClockTower.getInstance();

        assertSame(clockTower, ClockTower.getInstance());
        assertEquals(0, clockTower.getCapacity());
        assertFalse(clockTower.admit(new VisitingChild("Tom", Gender.Male, 10, 100)));

        TestBuilding building = new TestBuilding(50.0, 2);
        building.admit(new VisitingChild("Tom", Gender.Male, 10, 100));
        building.admit(new Goblin("Gob", Gender.Male, 30, 60));

        assertEquals(160, clockTower.computeTotalMagic(List.of(building)));
    }
}