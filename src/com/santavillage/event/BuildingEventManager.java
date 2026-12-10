package com.santavillage.event;

import com.santavillage.building.Building;
import com.santavillage.building.Cleanliness;
import java.util.Random;

/**
 * Gestionnaire d'événements aléatoires appliqué aux bâtiments ({@link Building}),
 * suivant leur état de propreté ({@link Cleanliness}).
 */
public class BuildingEventManager extends AbstractEventManager<Building, Cleanliness> {

    /**
     * Crée un gestionnaire d'événements pour bâtiments avec une instance {@link Random} par défaut.
     */
    public BuildingEventManager() {
        super();
    }
    /**
     * Crée un gestionnaire d'événements pour bâtiments avec un générateur aléatoire fourni.
     *
     * @param random générateur aléatoire non nul
     */
    public BuildingEventManager(Random random) {
        super(random);
    }
    /**
     * Retourne l'état de propreté par défaut d'un bâtiment.
     *
     * @return {@link Cleanliness#GOOD}
     */
    @Override
    protected Cleanliness getDefaultState() {
        return Cleanliness.GOOD;
    }
    /**
     * Salit le bâtiment, met à jour son état enregistré et retourne un message décrivant le nouvel état.
     *
     * @param building bâtiment concerné par l'événement
     * @return description de l'état résultant du bâtiment
     */
    @Override   
    protected String applyRandomEffect(Building building) {
        building.makeDirty();
        Cleanliness newState = building.isDirty() ? Cleanliness.BAD : Cleanliness.GOOD;
        currentStates.put(building, newState);
        return "état " + building.getClass().getSimpleName() + " " + newState;
    }
    /**
     * Retourne l'état de propreté courant d'un bâtiment.
     *
     * @param building bâtiment concerné
     * @return état de propreté actuel ou par défaut
     */
    public Cleanliness getBuildingState(Building building) {
        return getState(building);
    }
}