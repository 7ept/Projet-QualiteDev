package com.santavillage.event.state;

/**
 * État espiègle d'un personnage associé à une farce en cours.
 *
 * @param prank description de la farce
 */
public record PranksterState(String prank) implements CharacterState 
{   
    /**
     * Retourne l'effet sonore associé à l'état espiègle.
     *
     * @return message d'effet sonore malicieux
     */
    @Override
    public String getSoundEffect() {
        return "Rit de manière malicieuse.";
    }
}
