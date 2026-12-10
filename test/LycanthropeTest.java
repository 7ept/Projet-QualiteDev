package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.santavillage.character.*;

import java.util.ArrayList;
import java.util.List;

public class LycanthropeTest {

    @Test
    public void testLyc(){
        Lycanthrope lyc = new Lycanthrope("lycanroque", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);

        assertEquals(20, lyc.getStrength());
        assertEquals(1, lyc.getDomFactor());
        assertEquals(2, lyc.getImpetuosity());
    }

    @Test
    public void testAgeCategoriesAndLevel() {
        Lycanthrope young = new Lycanthrope("Young", Gender.Male, 10, 100, 10, 1, 1, Hierarchy.OMEGA, null);
        Lycanthrope adult = new Lycanthrope("Adult", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);
        Lycanthrope old = new Lycanthrope("Old", Gender.Male, 40, 100, 30, 2, 3, Hierarchy.OMEGA, null);

        assertEquals(AgeCategory.YOUNG, young.getAgeCat());
        assertEquals(AgeCategory.ADULT, adult.getAgeCat());
        assertEquals(AgeCategory.OLD, old.getAgeCat());
        assertEquals(94, adult.getLevel());
        assertEquals(144, old.getLevel());
    }

    @Test
    public void testGetAndSetPackAndRank() {
        Lycanthrope lyc = new Lycanthrope("lycanroque", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);
        Pack pack = new Pack("Moon Pack", new ArrayList<>(List.of(lyc)));

        assertSame(pack, lyc.getPack());
        assertTrue(pack.getMembers().contains(lyc));
        assertEquals(Hierarchy.OMEGA, lyc.setDomRank(Hierarchy.OMEGA));
        assertEquals(Hierarchy.OMEGA, lyc.getDomRank());
    }

    @Test
    public void testIsLone() {
        Lycanthrope lone = new Lycanthrope("Lone", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);
        Lycanthrope member = new Lycanthrope("Member", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);

        assertTrue(lone.isLone());
        new Pack("Moon Pack", new ArrayList<>(List.of(member)));
        assertFalse(member.isLone());
    }

    @Test
    public void testLoseAlphaChallengeAndBecomeLone() {
        Lycanthrope male = new Lycanthrope("Alpha", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.ALPHA,null);
        Lycanthrope member = new Lycanthrope("Omega", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);
        Pack pack = new Pack("Moon Pack", new ArrayList<>(List.of(male, member)));



        male.loseAlphaChallenge();
        assertTrue(member.canBecomeLone());

        assertTrue(member.becomeLone());
        assertTrue(member.isLone());
        assertNull(member.getDomRank());
        assertNull(member.getPack());
        assertFalse(pack.getMembers().contains(member));
    }

    @Test
    public void testCanBecomeLoneRequiresPackAndEligibleRank() {
        Lycanthrope omega = new Lycanthrope("Omega", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA , null);
        Lycanthrope beta = new Lycanthrope("Beta", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.BETA, null);
        Pack pack = new Pack("Moon Pack", new ArrayList<>(List.of(omega, beta)));

        omega.setPack(pack);
        beta.setPack(pack);
        omega.setDomRank(Hierarchy.OMEGA);

        assertTrue(omega.canBecomeLone());
        assertFalse(beta.canBecomeLone());
    }

    @Test
    public void testShowAndScream() {
        Lycanthrope lyc = new Lycanthrope("lycanroque", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);

        assertTrue(lyc.show().contains("Caractéristiques de lycanroque"));
        Howl howl = lyc.scream(Howls.PACK_BELONGING);
        assertSame(lyc, howl.getHowlingLycanthrope());
        assertEquals(Howls.PACK_BELONGING, howl.getHowl());
        assertTrue(howl.show().contains("Sa meute : Solitaire"));
    }

    @Test
    public void testTryDominationAndAggressiveness() {
        Lycanthrope aggressor = new Lycanthrope("Aggressor", Gender.Male, 20, 100, 30, 1, 2, Hierarchy.BETA, null);
        Lycanthrope target = new Lycanthrope("Target", Gender.Male, 20, 100, 20, 1, 1, Hierarchy.OMEGA, null);
        Lycanthrope aggressor2 = new Lycanthrope("Aggressor2", Gender.Male, 20, 100, 20, 1, 1, Hierarchy.BETA, null);

        assertTrue(aggressor.tryDomination(target));
        assertEquals(9, aggressor.getDomFactor());
        assertEquals(-8, target.getDomFactor());

        assertTrue(aggressor2.becomeAggressive(target));
        assertEquals(9, aggressor2.getDomFactor());
        assertEquals(-17, target.getDomFactor());
    }

    @Test
    public void testTryDominationFailsWithoutAValidTarget() {
        Lycanthrope aggressor = new Lycanthrope("Aggressor", Gender.Male, 20, 100, 20, 1, 1, Hierarchy.BETA , null);
        Lycanthrope target = new Lycanthrope("Target", Gender.Male, 20, 100, 50, 1, 1,Hierarchy.ALPHA, null);

        assertFalse(aggressor.tryDomination(target));
    }

    @Test
    public void testTransformAndBeFantastic() {
        Lycanthrope lyc = new Lycanthrope("lycanroque", Gender.Male, 20, 100, 20, 1, 2, Hierarchy.OMEGA, null);

        assertEquals("lycanroque se transforme en humain !", lyc.transform());
        assertEquals("lycanroque montre ses crocs !", lyc.beFantastic());
        assertEquals(121, lyc.getMagicBar());
        assertTrue(lyc.isCreature());
        assertTrue(lyc instanceof FantasticBeing);
    }
}
