package com.santavillage.event;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import com.santavillage.event.state.*;

import com.santavillage.character.Entertainer;
import com.santavillage.character.FantasticBeing;
import com.santavillage.character.Lycanthrope;
import com.santavillage.character.Worker;

import com.santavillage.character.LivingSnowman;
import com.santavillage.character.Character;

public class CharacterEventManager extends AbstractEventManager<Character, CharacterState> {
    private static final int FATIGUE_WORK_REFUSAL_THRESHOLD = 75;
    private static final int PRANK_MAGIC_LOSS = 20;
    private static final int PRANK_FATIGUE_PENALTY = 15;

    private final Set<Character> noisyCharacters = new HashSet<>();

    public CharacterEventManager() {
        super();
    }

    public CharacterEventManager(Random random) {
        super(random);
    }

    @Override
    protected CharacterState getDefaultState() {
        return new NormalState();
    }

    @Override
    protected String applyRandomEffect(Character character) {
        noisyCharacters.remove(character);
        if (character instanceof LivingSnowman) {
            CharacterState melting = new MeltingState();
            currentStates.put(character, melting);
            character.updateMagicBar(-15);
            return formatLog(character, melting);
        }
        int choice = random.nextInt(7);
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
                noisyCharacters.add(character);
                nextState = new PranksterState();
                break;
            case 3:
                if (character instanceof Worker worker) {
                    if (character.getFatigue() >= FATIGUE_WORK_REFUSAL_THRESHOLD) {
                        character.updateMagicBar(-10);
                        nextState = new PranksterState();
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
                    if (character instanceof Lycanthrope) {
                        noisyCharacters.add(character);
                    }
                    nextState = new NormalState();
                    currentStates.put(character, nextState);
                    return fantasticAction + "  " + formatLog(character, nextState);
                }
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();

            default:
                nextState = new NormalState();
                currentStates.put(character, nextState);
                return character.getName() + " émet : " + character.makeSound();
        }

        currentStates.put(character, nextState);
        return formatLog(character, nextState);

    }

    private String formatLog(Character character, CharacterState state) {
        return "état " + character.getName() + " -> " + state.getClass().getSimpleName() + " Son : "
                + state.getSoundEffect();
    }

    public CharacterState getCharacterState(Character character) {
        return getState(character);
    }

}
