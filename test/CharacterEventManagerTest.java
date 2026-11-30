package test;

import com.santavillage.event.*;
import com.santavillage.event.state.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;

public class CharacterEventManagerTest 
{

    private static class StubCharacter implements EventTargetCharacter 
    {
        String name = "Lutin";
        int hunger = 0;
        int fatigue = 0;
        int christmasMagic = 50;
        boolean indoors = false;
        boolean resting = false;

        @Override public String getName() 
        { 
            return name;
        }
        @Override public int getHunger() 
        { 
            return hunger; 
        }
        @Override public void setHunger(int hunger) 
        { 
            this.hunger = hunger; 
        }
        @Override public int getFatigue() 
        { 
            return fatigue; 
        }
        @Override public void setFatigue(int fatigue) 
        { 
            this.fatigue = fatigue; 
        }
        @Override public boolean isResting() 
        { 
            return resting; 
        }
        @Override public boolean isIndoors() 
        { 
            return indoors; 
        }
        @Override public void adjustChristmasMagic(int delta) 
        { 
            this.christmasMagic += delta; 
        }
        @Override public String emitSound() 
        { 
            return "Ho ho"; 
        }
    }

    private static class StubSnowman extends StubCharacter 
    {
        public StubSnowman() 
        {
            this.name = "Bonhomme";
            this.indoors = true;
        }
    }

    private CharacterEventManager<EventTargetCharacter> manager;
    private StubCharacter elf;

    @BeforeEach
    void setUp() 
    {
        elf = new StubCharacter();
        manager = new CharacterEventManager<>(new Random(42));
    }

    @Test
    void testInvalidInputsThrowException() 
    {
        assertThrows(NullPointerException.class, () -> 
        {
            manager.processRandomEvents(null, 0.5);
        });

        assertThrows(IllegalArgumentException.class, () -> 
        {
            manager.processRandomEvents(List.of(elf), -0.1);
        });

        assertThrows(IllegalArgumentException.class, () -> 
        {
            manager.processRandomEvents(List.of(elf), 1.5);
        });
    }
    @Test
    void testZeroProbabilityDoesNothing() 
    {
        List<String> logs = manager.processRandomEvents(List.of(elf), 0.0);

        assertTrue(logs.isEmpty());
        assertInstanceOf(NormalState.class, manager.getCharacterState(elf));
    }
    

    @Test
    void testSnowmanMeltsIndoors() 
    {
       StubSnowman snowman = new StubSnowman();

        List<String> logs = manager.processRandomEvents(List.of(snowman), 1.0);

        assertEquals(1, logs.size());
        assertInstanceOf(MeltingState.class, manager.getCharacterState(snowman));
        assertEquals(35, snowman.christmasMagic);
    }

    @Test
    void testHungerAndFatigueCapAt100() 
    {
        for (int i = 0; i < 20; i++) {
            manager.processRandomEvents(List.of(elf), 1.0);
        }

        assertTrue(elf.getHunger() > 0 && elf.getHunger() <= 100);
        assertTrue(elf.getFatigue() > 0 && elf.getFatigue() <= 100);
    }

    @Test
    void testDefaultStateIsNormal() 
    {

        assertInstanceOf(NormalState.class, manager.getCharacterState(elf));
       
    }
}