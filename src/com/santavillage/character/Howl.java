package com.santavillage.character;

public class Howl {

    private Lycanthrope howlingLycanthrope;
    private Howls howl;

    public Howl(Lycanthrope howlingLycanthrope, Howls howl){
        this.howlingLycanthrope = howlingLycanthrope;
        this.howl = howl;
    }

    public Lycanthrope getHowlingLycanthrope(){
        return howlingLycanthrope;
    }

    public Howls getHowl(){
        return howl;
    }

    public String show(){
        String packName = (howlingLycanthrope.getPack() != null) ? howlingLycanthrope.getPack().getName() : "Solitaire";
        String str = "Celui qui crie : " + howlingLycanthrope.getName() + "\nSa meute : " + packName + "\nType de hurlement : " + howl.getPrecision();
        System.out.println(str);
        return str;
    }
}