package com.santavillage.event;
import com.santavillage.building.Storehouse;
import com.santavillage.food.FoodType;
import java.util.Random;

/**
 * Gestionnaire d'événements aléatoires appliqué aux réserves ({@link Storehouse}),
 * ajoutant un bonus de nourriture d'un {@link FoodType} tiré au sort.
 */
public class ReserveEventManager extends AbstractEventManager<Storehouse, Integer> {
    /**
     * Crée un gestionnaire d'événements pour réserves avec une instance {@link Random} par défaut.
     */
    public ReserveEventManager() {
        super();
    }
    /**
     * Crée un gestionnaire d'événements pour réserves avec un générateur aléatoire fourni.
     *
     * @param random générateur aléatoire non nul
     */
    public ReserveEventManager(Random random) {
        super(random);
    }
    /**
     * Retourne la quantité bonus par défaut associée à une réserve sans événement enregistré.
     *
     * @return {@code 0}
     */
    @Override
    protected Integer getDefaultState() {
        return 0;
    }
    /**
     * Tire un type de nourriture et une quantité bonus entre 10 et 30, tente de l'ajouter
     * à la réserve, met à jour l'état enregistré en cas de succès et retourne le journal.
     *
     * @param reserve réserve cible recevant le bonus de nourriture
     * @return message indiquant l'ajout effectué ou la réserve pleine pour le type choisi
     */
    @Override
    protected String applyRandomEffect(Storehouse reserve) {
        FoodType[] types = FoodType.values();
        FoodType chosenType = types[random.nextInt(types.length)];
        int bonusAmount = 10 + random.nextInt(21);
        
        if (reserve.store(chosenType, bonusAmount)) {
            currentStates.put(reserve, bonusAmount);
            return "réserve : +" + bonusAmount + " " + chosenType;
        }
        return "réserve pleine pour " + chosenType;
    }
}