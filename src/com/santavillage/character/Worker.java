package com.santavillage.character;
/**
 * Personnage ou élément capable d'effectuer un travail.
 */
public interface Worker {
    /**
     * Exécute une action de travail.
     *
     * @return message décrivant le travail effectué
     */
    String work();
}