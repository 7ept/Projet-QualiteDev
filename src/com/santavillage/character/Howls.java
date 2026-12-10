package com.santavillage.character;

/**
 * Types de hurlements possibles pour un lycanthrope.
 */
public enum Howls {
    PACK_BELONGING("Appartenance à une meute"),
    /** Hurlement d'appartenance à une meute. */
    DOMINATION("Domination"),
    /** Hurlement de domination. */
    SUBMISSION("Soumission"),
    /** Hurlement de soumission. */
    AGGRESSIVENESS("Agressivité");
    /** Hurlement d'agressivité. */

    public final String precision;

    Howls(String precision){
        this.precision = precision;
    }
    /**
     * @return libellé précis du type de hurlement
     */
    public String getPrecision(){
        return this.precision;
    }
}
