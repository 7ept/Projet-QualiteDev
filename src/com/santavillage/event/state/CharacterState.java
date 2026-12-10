package com.santavillage.event.state;
/**
 * État scellé d'un personnage dans le village, associant un comportement d'état à un effet sonore.
 */
public sealed interface CharacterState permits NormalState, HungryState, ExhaustedState, PranksterState, MeltingState 
{   
    /**
     * Retourne l'effet sonore associé à cet état.
     *
     * @return message ou description de l'effet sonore
     */
    String getSoundEffect();
}
