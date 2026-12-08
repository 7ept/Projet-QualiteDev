package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.santavillage.character.Gender;
import com.santavillage.character.Lycanthrope;

public class LycanthropeTest {
    
    @Test 
    public void testLyc(){
        Lycanthrope lyc = new Lycanthrope("lycanroque", Gender.Male, 20, 100);

        assertEquals(20, lyc.getStrength());
        assertEquals(2, lyc.getDomFactor());
        assertEquals(3.5, lyc.getImpuosity());
    }
}
