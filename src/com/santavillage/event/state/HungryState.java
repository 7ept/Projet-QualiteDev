package com.santavillage.event.state;

/**
 * État indiquant qu'un personnage a faim, associé à son niveau de faim courant.
 *
 * @param hungerLevel niveau de faim du personnage
 */
public record HungryState(int hungerLevel) implements CharacterState 
{   
    /**
     * Retourne l'effet sonore associé à l'état de faim.
     *
     * @return message d'effet sonore de faim
     */
    @Override
    public String getSoundEffect() {
        return "Il a bien envie de graille un Tenders .";
    }
}
