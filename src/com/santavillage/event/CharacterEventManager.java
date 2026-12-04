package com.santavillage.event;
import java.util.Random;
import com.santavillage.event.state.*;
import com.santavillage.character.LivingSnowman;
import com.santavillage.character.Character;



public class  CharacterEventManager extends AbstractEventManager<Character, CharacterState>
{

    public CharacterEventManager()
    {
        super();
    }
    public CharacterEventManager(Random random)
    {
        super(random);
    }
    @Override
    protected CharacterState getDefaultState() {
        return new NormalState();
    }
    @Override 
    protected String applyRandomEffect(Character character)
    {
        if (character instanceof LivingSnowman)
            {
                CharacterState melting = new MeltingState();
                currentStates.put(character, melting);
                character.updateMagicBar(-15);
                return formatLog(character, melting);
            }   
            int choice = random.nextInt(3);
            CharacterState nextState;
            switch (choice) 
            {
                case 0:
                    int newHunger = Math.min(100, character.getHunger()+20);
                    character.setHunger(newHunger);
                    nextState = new HungryState(newHunger);
                    break;
                case 1:
                    int newFatigue = Math.min(100, character.getFatigue()+20);
                    character.setFatigue(newFatigue);
                    nextState = new ExhaustedState(newFatigue);
                    break;

                default:
                    return  character.getName() + " émet : " +character.makeSound();
            }
            currentStates.put(character, nextState);
            return formatLog(character, nextState);

    }
    private String formatLog(Character character, CharacterState state)
    {
        return "état " + character.getName()+ " -> "+ state.getClass().getSimpleName() + " Son : "+ state.getSoundEffect();  
    }

    public CharacterState getCharacterState(Character character)
    {
        return getState(character);
    }

}
