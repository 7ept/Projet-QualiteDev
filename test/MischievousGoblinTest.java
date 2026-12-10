package test;

import java.util.Random;
import com.santavillage.character.Gender;
import com.santavillage.character.Goblin;
import com.santavillage.character.MischievousGoblin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class MischievousGoblinTest {
        @Test
        void shouldEvolveGoblinAndPreserveStatsWhenProbabilityMatches() {
        Goblin goblin = new Goblin("Gribouille", Gender.MALE, 42, 80);
        goblin.setHunger(35);
        goblin.setFatigue(50);

        // 0.05 est inférieur à EVOLUTION_PROBABILITY donc déclenchement
        Random alwaysTrigger = new Random() {
            @Override
            public double nextDouble() {
                return 0.05;
            }
        };

        MischievousGoblin evolved = MischievousGoblin.tryEvolve(goblin, alwaysTrigger);

        assertNotNull(evolved);
        assertInstanceOf(MischievousGoblin.class, evolved);
        assertEquals("Gribouille", evolved.getName());
        assertEquals(Gender.MALE, evolved.getGender());
        assertEquals(42, evolved.getAge());
        assertEquals(80, evolved.getMagicBar());
        assertEquals(35, evolved.getHunger());
        assertEquals(50, evolved.getFatigue());
    }

    @Test
    void shouldNotEvolveWhenRandomIsAboveProbability() {
        Goblin goblin = new Goblin("Gribouille", Gender.MALE, 42, 80);

        // 0.90 >= EVOLUTION_PROBABILITY donc pas d'evolution
        Random neverTrigger = new Random() {
            @Override
            public double nextDouble() {
                return 0.90;
            }
        };

        assertNull(MischievousGoblin.tryEvolve(goblin, neverTrigger));
    }

    @Test
    void shouldNotEvolveAlreadyMischievousGoblin() {
        MischievousGoblin alreadyMischievous = new MischievousGoblin("Farceur", Gender.FEMALE, 30, 70);

        Random alwaysTrigger = new Random() {
            @Override
            public double nextDouble() {
                return 0.0;
            }
        };

        assertNull(MischievousGoblin.tryEvolve(alreadyMischievous, alwaysTrigger));
    }
}