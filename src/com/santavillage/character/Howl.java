package com.santavillage.character;

public class Howl {

    private Lycanthrope celuiQuiCrie;
    private Howls howl;

    public Howl(Lycanthrope celuiQuiCrie, Howls howl){
        this.celuiQuiCrie = celuiQuiCrie;
        this.howl = howl;
    }

    public Lycanthrope getCeluiQuiCrie(){
        return celuiQuiCrie;
    }

    public Howls getHowl(){
        return howl;
    }

    public String show(){
        String packName = (celuiQuiCrie.getPack() != null) ? celuiQuiCrie.getPack().getName() : "Solitaire";
        String str = "Celui qui crie : " + celuiQuiCrie.getName() + "\nSa meute : " + packName + "\nType de hurlement : " + howl.getPrecision();
        System.out.println(str);
        return str;
    }
}