package com.santavillage.event;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

/**
 * Base abstraite générique pour les gestionnaires d'événements aléatoires et d'états.
 *
 * @param <T> type des cibles soumises aux événements
 * @param <S> type des états associés à chaque cible
 */
public abstract class AbstractEventManager<T, S> {
    protected final Random random;
    protected final Map<T, S> currentStates = new HashMap<>();

    /**
     * Crée un gestionnaire d'événements avec une instance {@link Random} par défaut.
     */
    protected AbstractEventManager() {
        this(new Random());
    }

    /**
     * Crée un gestionnaire d'événements avec un générateur aléatoire fourni.
     *
     * @param random générateur aléatoire non nul
     * @throws NullPointerException si {@code random} est {@code null}
     */
    protected AbstractEventManager(Random random) {
        this.random = Objects.requireNonNull(random, "Random ne peut pas être null");
    }

    /**
     * Applique des effets aléatoires sur les cibles selon une probabilité donnée.
     *
     * @param targets collection des cibles à évaluer (aucun élément {@code null} autorisé)
     * @param probability probabilité d'occurrence comprise entre {@code 0.0} et {@code 1.0}
     * @return liste des journaux d'événements produits
     * @throws NullPointerException si {@code targets} ou l'un de ses éléments est {@code null}
     * @throws IllegalArgumentException si {@code probability} est hors de {@code [0.0, 1.0]}
     */
    public List<String> processRandomEvents(Collection<T> targets, double probability) {
        Objects.requireNonNull(targets, " collection ne peut pas être null");
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("La probabilité doit être entre 0.0 et 1.0");
        }

        List<String> logs = new ArrayList<>();
        for (T target : targets) {
            Objects.requireNonNull(target, "Un élément de la collection est null");
            if (random.nextDouble() < probability) {
                logs.add(applyRandomEffect(target));
            }
        }
        return logs;
    }
    /**
     * Retourne l'état courant d'une cible ou son état par défaut si non enregistré.
     *
     * @param target cible concernée
     * @return état courant ou état par défaut
     */
    public S getState(T target) {
        return currentStates.getOrDefault(target, getDefaultState());
    }
    /**
     * Applique un effet aléatoire spécifique à la cible et retourne le message correspondant.
     *
     * @param target cible affectée par l'événement
     * @return description de l'effet appliqué
     */
    protected abstract String applyRandomEffect(T target);

    /**
     * Fournit l'état par défaut attribué à une cible sans état enregistré.
     *
     * @return état par défaut
     */
    protected abstract S getDefaultState();
}