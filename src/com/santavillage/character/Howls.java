package com.santavillage.character;

/**
 * Types de hurlements possibles pour un lycanthrope.
 */
public enum Howls {
       /** Hurlement d'appartenance à une meute. */
    PACK_BELONGING("Appartenance à une meute"),
    /** Hurlement de domination. */
    DOMINATION("Domination"),
    /** Hurlement de soumission. */
    SUBMISSION("Soumission"),
    /** Hurlement d'agressivité. */
    AGGRESSIVENESS("Agressivité");
    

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
