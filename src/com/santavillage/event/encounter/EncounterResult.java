package com.santavillage.event.encounter;
import com.santavillage.character.Character;
import com.santavillage.event.encounter.EncounterOutcome.NoEncounter;

import java.util.Collections;
import java.util.List;

/**
 * Résultat immuable d'une résolution de rencontres, regroupant les événements survenus,
 * les personnages dévorés et les témoins affectés.
 *
 * @param outcomes liste non modifiable des issues de rencontre
 * @param devouredCharacters liste non modifiable des personnages dévorés
 * @param witnesses liste non modifiable des témoins ayant subi un traumatisme
 */
public record EncounterResult (List<EncounterOutcome> outcomes, List<Character> devouredCharacters, List<Character> witnesses) 
{
    /**
     * Crée un résultat en copiant défensivement chaque liste en liste non modifiable.
     *
     * @param outcomes liste des issues de rencontre
     * @param devouredCharacters liste des personnages dévorés
     * @param witnesses liste des témoins
     */
    public EncounterResult(List<EncounterOutcome> outcomes, List<Character> devouredCharacters, List<Character> witnesses) 
    {
        this.outcomes = List.copyOf(outcomes);
        this.devouredCharacters = List.copyOf(devouredCharacters);
        this.witnesses = List.copyOf(witnesses);
    }
    /**
     * Retourne un résultat indiquant qu'aucune rencontre n'a eu lieu.
     *
     * @return instance de {@code EncounterResult} contenant un unique {@link NoEncounter}
     */
    public static EncounterResult noEncounter() {
    return new EncounterResult(
        Collections.singletonList(new NoEncounter()),
        Collections.emptyList(),
        Collections.emptyList()
    );
}
    
}
