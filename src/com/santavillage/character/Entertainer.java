package com.santavillage.character;
/**
 * Personnage ou élément capable de divertir.
 */
public interface Entertainer {
    /**
     * Déclenche une animation ou un divertissement.
     *
     * @return message décrivant l'animation
     */
    String entertain();
}