package com.santavillage.character;

public enum Howls {
    PACK_BELONGING("Appartenance à une meute"),
    DOMINATION("Domination"),
    SUBMISSION("Soumission"),
    AGGRESSIVENESS("Agressivité");

    public final String precision;

    Howls(String precision){
        this.precision = precision;
    }

    public String getPrecision(){
        return this.precision;
    }
}
