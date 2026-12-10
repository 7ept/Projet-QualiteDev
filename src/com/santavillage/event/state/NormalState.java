package com.santavillage.event.state;
/**
 * État normal d'un personnage lorsque aucune condition particulière ne s'applique.
 */
public record NormalState() implements CharacterState 
{   
    /**
     * Retourne l'effet sonore associé à l'état normal.
     *
     * @return message d'effet sonore normal
     */
    @Override
    public String getSoundEffect() {
        return "la  chose se sent normalement normal.";
    }
}
