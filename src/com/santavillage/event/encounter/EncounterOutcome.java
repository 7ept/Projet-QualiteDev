package com.santavillage.event.encounter;

public sealed interface EncounterOutcome 
{
    record Devoured(String predatorName, String victimName) implements EncounterOutcome {}
    record WitnessTrauma(String witnessName, int magicLost) implements EncounterOutcome {}
    record NoEncounter() implements EncounterOutcome {}
}