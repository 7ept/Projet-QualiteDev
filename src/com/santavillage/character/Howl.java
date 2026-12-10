package com.santavillage.character;

public class Howl {

    private Lycanthrope HowlingOne;
    private Howls howl;

    public Howl(Lycanthrope HowlingOne, Howls howl){
        this.HowlingOne = HowlingOne;
        this.howl = howl;
    }

    public Lycanthrope getHowlingOne(){
        return HowlingOne;
    }

    public Howls getHowl(){
        return howl;
    }

    public String show(){
        String packName = (HowlingOne.getPack() != null) ? HowlingOne.getPack().getName() : "Solitaire";
        String str = "Celui qui crie : " + HowlingOne.getName() + "\nSa meute : " + packName + "\nType de hurlement : " + howl.getPrecision();
        System.out.println(str);
        return str;
    }
}