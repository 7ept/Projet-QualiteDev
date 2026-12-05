package com.santavillage.event.encounter;
import com.santavillage.character.Character;
import com.santavillage.character.Lycanthrope;
import com.santavillage.event.encounter.EncounterOutcome.Devoured;
import com.santavillage.event.encounter.EncounterOutcome.WitnessTrauma;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import com.santavillage.character.Humanoid;

public class EncounterManager {
    private static final double SLEEPING_RISK_PROBABILITY = 0.25;
    private static final double NOISE_RISK_PROBABILITY = 0.5;
    private static final double LYCANTHROPE_RISK_BONUS = 0.4;
    private static final int WITNESS_MAGIC_LOSS = 15;

    private final Random random;

    public EncounterManager() {
        this(new Random());
    }

    public EncounterManager(Random random) {
        this.random = Objects.requireNonNull(random);
    }

    public EncounterResult resolveEncounters(List<Character> characters, double baseProbability, boolean isNoisy) {
        Objects.requireNonNull(characters);
        if (baseProbability < 0.0 || baseProbability > 1.0) {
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
            return EncounterResult.noEncounter();
        }
        List<EncounterOutcome> outcomes = new ArrayList<>();
        List<Character> devouredCharacters = new ArrayList<>();
        List<Character> witnesses = new ArrayList<>();

        for (Character target : humanoids) {
            double risk = baseProbability;
            if (target.isSleepy()) {
                risk += SLEEPING_RISK_PROBABILITY;
            }
            if (isNoisy) {
                risk += NOISE_RISK_PROBABILITY;
            }
            if (hasLycanthrope) {
                risk += LYCANTHROPE_RISK_BONUS;
            }
            risk = Math.min(1.0, risk);

            if (random.nextDouble() < risk) {
                Character predator = predators.get(random.nextInt(predators.size()));
                devouredCharacters.add(target);
                outcomes.add(new Devoured(predator.getName(), target.getName()));

                for (Character witness : humanoids) {
                    if (witness != target && !devouredCharacters.contains(witness)) {
                        witness.updateMagicBar(-WITNESS_MAGIC_LOSS);
                        witnesses.add(witness);
                        outcomes.add(new WitnessTrauma(witness.getName(), WITNESS_MAGIC_LOSS));
                    }
                }
            }
        }
        if (outcomes.isEmpty()) {
            return EncounterResult.noEncounter();
        }
        return new EncounterResult(outcomes, devouredCharacters, witnesses);

    }

    private boolean isPredator(Character character) {
        return character instanceof Lycanthrope;
    }

    private boolean isHumanoid(Character character) {
        return character instanceof Humanoid;
    }
}
