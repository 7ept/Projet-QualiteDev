package com.santavillage.event.state;
/**
 * État indiquant qu'un personnage est en train de fondre ou de craquer émotionnellement.
 */
public record MeltingState() implements CharacterState 
{   
    /**
     * Retourne l'effet sonore associé à cet état.
     *
     * @return message d'effet sonore
     */
    @Override
    public String getSoundEffect() {
        return "Le pauvre il a un chagrin il pleure .";
    }
}
