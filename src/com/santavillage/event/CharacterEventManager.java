package com.santavillage.event;

import java.util.Random;

import com.santavillage.event.state.CharacterState;
import com.santavillage.character.Entertainer;
import com.santavillage.character.FantasticBeing;

import com.santavillage.character.Worker;
import com.santavillage.event.state.ExhaustedState;
import com.santavillage.character.LivingSnowman;
import com.santavillage.character.PostalElf;
import com.santavillage.character.Character;
import com.santavillage.event.state.HungryState;
import com.santavillage.event.state.MeltingState;
import com.santavillage.event.state.NormalState;
import com.santavillage.event.state.PranksterState;

/**
 * Gestionnaire d'événements aléatoires et d'états appliqué aux personnages ({@link Character}),
 * déclenchant des variations de faim, de fatigue, de magie et d'actions selon leur type ou rôle.
 */
public class CharacterEventManager extends AbstractEventManager<Character, CharacterState> {
    private static final int FATIGUE_WORK_REFUSAL_THRESHOLD = 75;
    private static final int PRANK_MAGIC_LOSS = 20;
    private static final int PRANK_FATIGUE_PENALTY = 15;
    /**
     * Crée un gestionnaire d'événements pour personnages avec une instance {@link Random} par défaut.
     */
    public CharacterEventManager() {
        super();
    }
    /**
     * Crée un gestionnaire d'événements pour personnages avec un générateur aléatoire fourni.
     *
     * @param random générateur aléatoire non nul
     */
    public CharacterEventManager(Random random) {
        super(random);
    }
    /**
     * Retourne l'état par défaut attribué à un personnage sans état enregistré.
     *
     * @return une nouvelle instance de {@link NormalState}
     */
    @Override
    protected CharacterState getDefaultState() {
        return new NormalState();
    }
    /**
     * Applique un événement aléatoire sur le personnage, met à jour ses jauges et son {@link CharacterState},
     * puis retourne le message de journalisation correspondant.
     *
     * @param character personnage soumis à l'événement
     * @return chaîne décrivant l'action, le nouvel état et l'effet sonore associé
     */
    @Override
    protected String applyRandomEffect(Character character) {
      
        if (character instanceof LivingSnowman  &&random.nextDouble() < 0.25) {
            CharacterState melting = new MeltingState();
            currentStates.put(character, melting);
            character.updateMagicBar(-15);
            return formatLog(character, melting);
        }
        int choice = random.nextInt(8);
        CharacterState nextState;
        switch (choice) {
            case 0:
                int newHunger = Math.min(100, character.getHunger() + 20);
                character.setHunger(newHunger);
                nextState = new HungryState(newHunger);
                break;
            case 1:
                int newFatigue = Math.min(100, character.getFatigue() + 20);
                character.setFatigue(newFatigue);
                nextState = new ExhaustedState(newFatigue);
                break;
            case 2:
                int prankFatigue = Math.min(100, character.getFatigue() + PRANK_FATIGUE_PENALTY);
                character.setFatigue(prankFatigue);
                character.updateMagicBar(-PRANK_MAGIC_LOSS);
                if (character instanceof PostalElf) {
                    nextState = new PranksterState("fatigué");    
                }
                else
                {
                    nextState = new  NormalState();
                }
                break;
            case 3:
                if (character instanceof Worker worker) {
                    if (character.getFatigue() >= FATIGUE_WORK_REFUSAL_THRESHOLD) {
                        character.updateMagicBar(-10);
                        if (character instanceof PostalElf) 
                        {
                            nextState = new PranksterState(" fait grève ");    
                        }
                        else
                        {
                            nextState = new  ExhaustedState(character.getFatigue());
                        }
                        currentStates.put(character, nextState);
                        return character.getName() + " est trop fatigué et fait grève ! | "
                        + formatLog(character, nextState);
                    }
                    String workAction = worker.work();
                    nextState = new ExhaustedState(character.getFatigue());
                    currentStates.put(character, nextState);
                    return workAction + " " + formatLog(character, nextState);
                }
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();

            case 4:
                if (character instanceof Entertainer entertainer) {
                    String entertainAction = entertainer.entertain();
                    nextState = new NormalState();
                    currentStates.put(character, nextState);
                    return entertainAction + "  " + formatLog(character, nextState);
                }
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();

            case 5:
                if (character instanceof FantasticBeing fantasticBeing) {
                    String fantasticAction = fantasticBeing.beFantastic();
                    nextState = new NormalState();
                    currentStates.put(character, nextState);
                    return fantasticAction + "  " + formatLog(character, nextState);
                }
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();
            case 6:
                return character.getName() + " ne fait rien ce tour-ci.";

            default:
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();
        }

        currentStates.put(character, nextState);
        return formatLog(character, nextState);

    }
    /**
     * Formate une ligne de journal indiquant le nom du personnage, son état et son effet sonore.
     *
     * @param character personnage concerné
     * @param state état courant du personnage
     * @return message de journal formaté
     */
    private String formatLog(Character character, CharacterState state) {
        return "état " + character.getName() + " -> " + state.getClass().getSimpleName() + " Son : "
                + state.getSoundEffect();
    }
    /**
     * Retourne l'état courant enregistré pour le personnage, ou l'état par défaut.
     *
     * @param character personnage concerné
     * @return état courant du personnage
     */
    public CharacterState getCharacterState(Character character) {
        return getState(character);
    }

}
