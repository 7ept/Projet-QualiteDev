package com.santavillage.character;

/**
 * Représente un hurlement émis par un lycanthrope.
 */
public class Howl {

    private Lycanthrope howlingLycanthrope;
    private Howls howl;

    /**
     * Crée un hurlement associé à un lycanthrope et à un type de hurlement.
     *
     * @param howlingLycanthrope lycanthrope qui hurle
     * @param howl type de hurlement
     */
    public Howl(Lycanthrope howlingLycanthrope, Howls howl){
        this.howlingLycanthrope = howlingLycanthrope;
        this.howl = howl;
    }
    /**
     * @return le lycanthrope qui hurle
     */
    public Lycanthrope getHowlingLycanthrope(){
        return howlingLycanthrope;
    }
    /**
     * @return le type de hurlement
     */
    public Howls getHowl(){
        return howl;
    }
    /**
     * Affiche et retourne les détails du hurlement (auteur, meute et type).
     *
     * @return chaîne formatée décrivant le hurlement
     */
    public String show(){
        String packName = (howlingLycanthrope.getPack() != null) ? howlingLycanthrope.getPack().getName() : "Solitaire";
        String str = "Celui qui crie : " + howlingLycanthrope.getName() + "\nSa meute : " + packName + "\nType de hurlement : " + howl.getPrecision();
        System.out.println(str);
        return str;
    }
}