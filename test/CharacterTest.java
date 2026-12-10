package test;

import com.santavillage.character.*;
import com.santavillage.food.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CharacterTest {

    @Test
    public void testVisitingChildDoublesMagic() {

        VisitingChild child = new VisitingChild("Glora", Gender.Female, 23, 100);
        child.updateMagicBar(10);

        assertEquals(120, child.getMagicBar());
    }

    @Test
    public void testGetName() {
        LivingSnowman snowman = new LivingSnowman("Snowy" , Gender.Male , 20 , 100);

        assertEquals("Snowy", snowman.getName());
    }

    @Test
    public void testGetAge() {
        Lycanthrope lyc = new Lycanthrope("Lycanroque" , Gender.Male , 19 , 100,20,1,2 , Hierarchy.OMEGA, null);

        assertEquals(19, lyc.getAge());
    }

    @Test
    public void testGetGender(){
        NorthernSpirit nor = new NorthernSpirit("Norbert" , Gender.Male , 40 , 100);

        assertEquals(Gender.Male , nor.getGender());
    }

    @Test
    public void testGetAndSetHunger(){
        PostalElf post = new PostalElf("Postich" , Gender.Male , 25 , 100);
        post.setHunger(10);

        assertEquals(10 , post.getHunger());
    }

    @Test
    public void testGetAndSetFatigue(){
        VisitingChild visi = new VisitingChild("Nevot" , Gender.Male , 36 , 100);
        visi.setFatigue(80);

        assertEquals(80 , visi.getFatigue());
    }

    @Test
    public void testSleepy(){
        Goblin gob = new Goblin("Mathieu" , Gender.Male , 21 , 30);
        
        assertFalse(gob.isSleepy());
    }

    @Test
    public void testMakeSound(){
        Goblin gob = new Goblin("Kenzi" , Gender.Male , 19 , 100);

        assertEquals("Kenzi a fait un son !" , gob.makeSound());
    }

    @Test 
    public void testMove(){
        Goblin gob = new Goblin("Kenzi" , Gender.Male , 19 , 100);

        assertEquals("Kenzi se dirige vers nomBuilding" , gob.move("nomBuilding"));
    }

    @Test 
    public void testEat(){
        Goblin gob = new Goblin("Kenzi" , Gender.Male , 19 , 100);

        assertEquals("Kenzi a mangé BISCUITS , maintenant sa faim est à 5" , gob.eat(FoodType.BISCUITS));
    }

    @Test
    public void testGoes2rest(){
        Goblin gob = new Goblin("Kenzi" , Gender.Male , 19 , 100);

        assertEquals("Kenzi se repose...Zzz" , gob.goesToRest(true));
    }

    @Test
    public void testEatNeverBelowZero() {
        Goblin gob = new Goblin("Kenzi", Gender.Male, 19, 100);
        gob.setHunger(5);
        gob.eat(FoodType.BISCUITS);

        assertTrue(gob.getHunger() >= 0);
    }

    @Test
    public void testRestUpdatesSleepyAndFatigue() {
        PostalElf elf = new PostalElf("Postich", Gender.Male, 25, 100);
        elf.setFatigue(50);

        elf.goesToRest(true);
        assertTrue(elf.isSleepy());
        assertEquals(30, elf.getFatigue());

        elf.goesToRest(false);
        assertFalse(elf.isSleepy());
    }

    @Test
    public void testUpdateMagicBarStandard() {
        Goblin gob = new Goblin("Kenzi", Gender.Male, 19, 40);
        gob.updateMagicBar(15);

        assertEquals(55, gob.getMagicBar());
    }

    @Test
    public void testHumanoidAndCreatureHierarchy() {
        Santa santa = new Santa("Santa", Gender.Male, 200, 100);
        VisitingChild child = new VisitingChild("Glora", Gender.Female, 10, 50);
        PostalElf elf = new PostalElf("Elf", Gender.Female, 45, 80);

        Goblin gob = new Goblin("Gob", Gender.Male, 30, 60);
        LivingSnowman snowman = new LivingSnowman("Snowy", Gender.Male, 5, 50);
        Lycanthrope lyc = new Lycanthrope("Lycan", Gender.Male, 28, 70 , 10 , 12, 1 , Hierarchy.CHI, null);
        NorthernSpirit spirit = new NorthernSpirit("Spirit", Gender.Female, 150, 90);

        assertInstanceOf(Humanoid.class, santa);
        assertInstanceOf(Humanoid.class, child);

        assertInstanceOf(Creature.class, elf);
        assertInstanceOf(Creature.class, gob);
        assertInstanceOf(Creature.class, snowman);
        assertInstanceOf(Creature.class, lyc);
        assertInstanceOf(Creature.class, spirit);
    }

    @Test
    public void testIsHumanoid() {
        Santa santa = new Santa("Santa", Gender.Male, 200, 100);
        VisitingChild child = new VisitingChild("Glora", Gender.Female, 10, 50);
        Goblin goblin = new Goblin("Gob", Gender.Male, 30, 60);

        assertTrue(santa.isHumanoid());
        assertTrue(child.isHumanoid());
        assertFalse(goblin.isHumanoid());
    }

    @Test
    public void testIsCreature() {
        Goblin goblin = new Goblin("Gob", Gender.Male, 30, 60);
        LivingSnowman snowman = new LivingSnowman("Snowy", Gender.Male, 5, 50);
        Santa santa = new Santa("Santa", Gender.Male, 200, 100);

        assertTrue(goblin.isCreature());
        assertTrue(snowman.isCreature());
        assertFalse(santa.isCreature());
    }

    @Test
    public void testRolesAndInterfaces() {
        ChristmasFairy fairy = new ChristmasFairy("Fee", Gender.Female, 20, 100);
        Goblin gob = new Goblin("Gob", Gender.Male, 30, 100);
        PostalElf elf = new PostalElf("Postich", Gender.Male, 25, 100);
        VisitingChild child = new VisitingChild("Glora", Gender.Female, 23, 100);
        LivingSnowman snowman = new LivingSnowman("Snowy", Gender.Male, 20, 100);

        assertInstanceOf(Worker.class, fairy);
        assertInstanceOf(Worker.class, gob);
        assertInstanceOf(Worker.class, elf);

        assertInstanceOf(Entertainer.class, gob);
        assertInstanceOf(Entertainer.class, child);

        assertInstanceOf(FantasticBeing.class, fairy);
        assertInstanceOf(FantasticBeing.class, gob);
        assertInstanceOf(FantasticBeing.class, snowman);
    }
}
