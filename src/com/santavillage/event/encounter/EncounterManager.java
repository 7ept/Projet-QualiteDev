package com.santavillage.event.encounter;
import com.santavillage.character.Character;
import com.santavillage.character.LivingSnowman;
import com.santavillage.character.Lycanthrope;
import com.santavillage.character.NorthernSpirit;
import com.santavillage.event.encounter.EncounterOutcome.Devoured;
import com.santavillage.event.encounter.EncounterOutcome.NoEncounter;
import com.santavillage.event.encounter.EncounterOutcome.WitnessTrauma;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;


public class EncounterManager 
{
    private static final double SLEEPING_RISK_PROBABILITY = 0.25;
    private static final double NOISE_RISK_PROBABILITY = 0.5;
    private static final double LYCANTHROPE_RISK_BONUS = 0.4;
    private static final int WITNESS_MAGIC_LOSS = 15;
    
    private final Random random;

    public EncounterManager() 
    {
        this(new Random());
    }

    public EncounterManager(Random random) 
    {
        this.random = Objects.requireNonNull(random);
    }
    
    public EncounterResult resolveEncounters(List<Character> characters, double baseProbability, boolean isNoisy)
    {
        Objects.requireNonNull(characters);
        if (baseProbability < 0.0 || baseProbability > 1.0) 
        {
            throw new IllegalArgumentException("Base probability doit etre entre 0.0 et 1.0");
        }
        List<Character> predators = new ArrayList<>();
        List<Character> humanoids = new ArrayList<>();
        boolean hasLycanthrope = false;
        Iterator<Character> it = characters.iterator();
        while (it.hasNext()) {
            Character current = it.next();
            if (current == null) {
                continue;
            }
            if (isPredator(current)) {
                predators.add(current);
                if (current instanceof Lycanthrope) {
                    hasLycanthrope = true;
                }
            } else if (isHumanoid(current)) {
                humanoids.add(current);
            }
        }

        if (predators.isEmpty() || humanoids.isEmpty()) {
            return new EncounterResult(List.of(new NoEncounter()), List.of(), List.of());
        }
    }
    
        private boolean isPredator(Character character) {
        return character instanceof Lycanthrope;
        }

        private boolean isHumanoid(Character character) {
        return !(character instanceof Lycanthrope)
            && !(character instanceof LivingSnowman)
            && !(character instanceof NorthernSpirit);
        }
}

