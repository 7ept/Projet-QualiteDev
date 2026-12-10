package com.santavillage.character;

/**
 * Représente le Père Noël (Singleton).
 */
public class Santa{
    private static final Santa INSTANCE = new Santa();

    /**
     * @return l'instance unique de {@code Santa}
     */
    public static Santa getInstance() {
        return INSTANCE;
    }
}