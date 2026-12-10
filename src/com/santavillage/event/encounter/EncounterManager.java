package com.santavillage.event.encounter;

import com.santavillage.character.Character;
import com.santavillage.event.encounter.EncounterOutcome.Devoured;
import com.santavillage.event.encounter.EncounterOutcome.WitnessTrauma;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import com.santavillage.character.Humanoid;
import com.santavillage.character.Creature;
/**
 * Gère la résolution des rencontres entre prédateurs ({@link Creature} non humanoïdes)
 * et cibles {@link Humanoid} au sein d'un groupe de personnages.
 */
public class EncounterManager {
    private static final double SLEEPING_RISK_PROBABILITY = 0.25;
    private static final double NOISE_RISK_PROBABILITY = 0.5;
    private static final int WITNESS_MAGIC_LOSS = 15;

    private final Random random;

    /**
     * Crée un gestionnaire de rencontres avec une instance {@link Random} par défaut.
     */
    public EncounterManager() {
        this(new Random());
    }
    /**
     * Crée un gestionnaire de rencontres avec un générateur aléatoire fourni (utile pour les tests).
     *
     * @param random générateur aléatoire non nul
     */
    public EncounterManager(Random random) {
        this.random = Objects.requireNonNull(random);
    }
    /**
     * Évalue et résout les rencontres potentielles entre prédateurs et humanoïdes.
     *
     * @param characters liste des personnages présents (les éléments {@code null} sont ignorés)
     * @param baseProbability probabilité de base comprise entre {@code 0.0} et {@code 1.0}
     * @param isNoisy {@code true} si l'environnement est bruyant (ajoute un malus de risque)
     * @return le résultat agrégé des rencontres ({@link EncounterResult})
     * @throws NullPointerException si {@code characters} est {@code null}
     * @throws IllegalArgumentException si {@code baseProbability} est hors de l'intervalle {@code [0.0, 1.0]}
     */
    public EncounterResult resolveEncounters(List<Character> characters, double baseProbability, boolean isNoisy) {
        Objects.requireNonNull(characters);
        if (baseProbability < 0.0 || baseProbability > 1.0) {
            throw new IllegalArgumentException("Base probability doit etre entre 0.0 et 1.0");
        }
        List<Character> predators = new ArrayList<>();
        List<Character> humanoids = new ArrayList<>();

        Iterator<Character> it = characters.iterator();
        while (it.hasNext()) {
            Character current = it.next();
            if (current == null) {
                continue;
            }
            
            if (isPredator(current)) {
                predators.add(current);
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

                if (isNoisy) {
                    risk += NOISE_RISK_PROBABILITY;
                }
                if (target.isSleepy()) {
                    risk += SLEEPING_RISK_PROBABILITY;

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
            return new EncounterResult(outcomes, devouredCharacters, witnesses);}

    
        

    /**
     * Indique si le personnage est considéré comme prédateur (créature non humanoïde).
     *
     * @param character personnage à tester
     * @return {@code true} si c'est un prédateur
     */
    private boolean isPredator(Character character) {
        return character instanceof Creature && !isHumanoid(character);
    }

    /**
     * Indique si le personnage est un humanoïde.
     *
     * @param character personnage à tester
     * @return {@code true} si c'est un humanoïde
     */
    private boolean isHumanoid(Character character) {
        return character instanceof Humanoid;
    }
}


