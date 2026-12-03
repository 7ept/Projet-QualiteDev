package com.santavillage.event.encounter;
import com.santavillage.character.Character;
import com.santavillage.event.encounter.EncounterOutcome.NoEncounter;

import java.util.Collections;
import java.util.List;

public record EncounterResult (List<EncounterOutcome> outcomes, List<Character> devouredCharacters, List<Character> witnesses) 
{
    
    public EncounterResult(List<EncounterOutcome> outcomes, List<Character> devouredCharacters, List<Character> witnesses) 
    {
        this.outcomes = List.copyOf(outcomes);
        this.devouredCharacters = List.copyOf(devouredCharacters);
        this.witnesses = List.copyOf(witnesses);
    }
    public static EncounterResult noEncounter() {
    return new EncounterResult(
        Collections.singletonList(new NoEncounter()),
        Collections.emptyList(),
        Collections.emptyList()
    );
}
    
}
