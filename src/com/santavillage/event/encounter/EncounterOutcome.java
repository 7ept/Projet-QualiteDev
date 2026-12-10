package com.santavillage.event.encounter;
/**
 * Résultat scellé représentant l'issue d'une rencontre dans le village.
 */
public sealed interface EncounterOutcome 
{
    /**
     * Indique qu'une cible a été dévorée par un prédateur.
     *
     * @param predatorName nom du prédateur
     * @param victimName nom de la victime
     */
    record Devoured(String predatorName, String victimName) implements EncounterOutcome {}
    /**
     * Indique qu'un témoin a subi un traumatisme faisant baisser sa magie.
     *
     * @param witnessName nom du témoin
     * @param magicLost points de magie perdus
     */
    record WitnessTrauma(String witnessName, int magicLost) implements EncounterOutcome {}
    /**
     * Indique qu'aucune rencontre ne s'est produite.
     */
    record NoEncounter() implements EncounterOutcome {}
}