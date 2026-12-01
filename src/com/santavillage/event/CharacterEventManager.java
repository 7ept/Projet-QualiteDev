package com.santavillage.event;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import com.santavillage.event.state.*;
import com.santavillage.character.LivingSnowman;
import com.santavillage.character.Character;



public class  CharacterEventManager
{
    private final Random random;
    private final Map<Character, CharacterState> currentStates = new HashMap<>();
    public CharacterEventManager()
    {
        this(new Random());


    }
    public CharacterEventManager(Random random)
    {
        this.random =Objects.requireNonNull(random);
    }
    public List<String> processRandomEvents(Collection<Character> characters, double probability)
    {
        Objects.requireNonNull(characters);
        
        if (probability <0.0|| probability> 1.0)
        {
            throw new IllegalArgumentException("impossible ");
        }
        List<String> logs = new ArrayList<>();
        Iterator<Character> it = characters.iterator();
        while (it.hasNext()) 
        {
            Character character = it.next();
            if(random.nextDouble()<= probability)
                {
                    logs.add(applyRandomEffect(character));
                }    
        }
        return logs;
       
    }
    private String applyRandomEffect(Character character)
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
        return currentStates.getOrDefault(character, new NormalState());
    }

}
