package com.santavillage.event.state;

/**
 * État indiquant qu'un personnage est épuisé, associé à son niveau de fatigue courant.
 *
 * @param fatigueLevel niveau de fatigue du personnage
 */
public record ExhaustedState(int fatigueLevel) implements CharacterState 
{   
    /**
     * Retourne l'effet sonore associé à l'état d'épuisement.
     *
     * @return message d'effet sonore d'épuisement
     */
    @Override
    public String getSoundEffect() {
        return "bro est épuisé";
    }
}
