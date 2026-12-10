package test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import com.santavillage.character.Gender;
import com.santavillage.character.Hierarchy;
import com.santavillage.character.Lycanthrope;
import com.santavillage.character.Santa;
import com.santavillage.character.VisitingChild;
import com.santavillage.event.encounter.EncounterManager;
import com.santavillage.event.encounter.EncounterOutcome.NoEncounter;
import com.santavillage.event.encounter.EncounterResult;
import com.santavillage.character.Creature;

public class EncounterManagerTest {

    @Test
    void noPredator() {
        EncounterManager manager = new EncounterManager();
        Santa santa = new Santa("Père Noël", Gender.Male, 100, 100);

        EncounterResult result = manager.resolveEncounters(List.of(santa), 0.5, false);

        assertInstanceOf(NoEncounter.class, result.outcomes().get(0));
        assertTrue(result.devouredCharacters().isEmpty());
    }

    @Test
    void guaranteedAttack() {
        EncounterManager manager = new EncounterManager();
        Lycanthrope loup = new Lycanthrope("Lou", Gender.Male, 10, 40, 6, 1, 1, Hierarchy.OMEGA, null);
        VisitingChild enfant = new VisitingChild("Léo", Gender.Male, 10, 50);

        EncounterResult result = manager.resolveEncounters(List.of(loup, enfant), 1.0, false);

        assertEquals(1, result.devouredCharacters().size());
        assertEquals(enfant, result.devouredCharacters().get(0));
    }
    @Test
    void anyCreatureCanDevour() {
        EncounterManager manager = new EncounterManager();
        Creature autreCreature = new Creature("Créature Mystère", Gender.Female, 80, 100) {};
        VisitingChild enfant = new VisitingChild("Léo", Gender.Male, 10, 50);

        EncounterResult result = manager.resolveEncounters(List.of(autreCreature, enfant), 1.0, false);

        assertEquals(1, result.devouredCharacters().size());
        assertEquals(enfant, result.devouredCharacters().get(0));
    }

    @Test
    void invalidProbability() {
        EncounterManager manager = new EncounterManager();

        assertThrows(IllegalArgumentException.class, () -> {
            manager.resolveEncounters(List.of(), -0.5, false);
        });
    }
}