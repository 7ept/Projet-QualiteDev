package test;

import com.santavillage.Character.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CharacterTest {

    @Test
    public void testVisitingChildDoublesMagic() {

        VisitingChild child = new VisitingChild("Glora", Gender.Female, 23, 100);
        child.updateMagicBar(10);

        assertEquals(120, child.getMagicBar());
    }
}
