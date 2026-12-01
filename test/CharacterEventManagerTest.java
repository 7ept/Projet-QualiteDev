package test;

import com.santavillage.event.CharacterEventManager;
import com.santavillage.event.state.MeltingState;
import com.santavillage.event.state.NormalState;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Random;
import com.santavillage.character.Character;
import com.santavillage.character.Gender;
import com.santavillage.character.Goblin;
import com.santavillage.character.LivingSnowman;
public class CharacterEventManagerTest 

{
        private CharacterEventManager manager;
        private Character goblin;

        @BeforeEach
        void setUp() 
        {
        goblin = new Goblin("Gringotts", Gender.Male, 120, 50);
        manager = new CharacterEventManager(new Random(42));
        }

    @Test
    void testInvalidInputs() {
        assertThrows(NullPointerException.class, () -> manager.processRandomEvents(null, 0.5));
        assertThrows(IllegalArgumentException.class, () -> manager.processRandomEvents(List.of(goblin), 1.5));
    }
        
    
    @Test
    void testNoEventTriggered() {
        assertTrue(manager.processRandomEvents(List.of(goblin), 0.0).isEmpty());
        assertInstanceOf(NormalState.class, manager.getCharacterState(goblin));
    }

    @Test
    void testEventsAndCap() {
        for (int i = 0; i < 20; i++) {
            manager.processRandomEvents(List.of(goblin), 1.0);
        }
        assertTrue(goblin.getHunger() <= 100 && goblin.getFatigue() <= 100);

        LivingSnowman snowman = new LivingSnowman("Olaf", Gender.Male, 5, 50); 
        int initialMagic = snowman.getMagicBar();
        manager.processRandomEvents(List.of(snowman), 1.0);

        assertInstanceOf(MeltingState.class, manager.getCharacterState(snowman));
        assertEquals(initialMagic - 15, snowman.getMagicBar());
    }
}
