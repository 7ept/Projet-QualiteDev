package com.santavillage.character;

import com.santavillage.batiment.*;
public class Lycanthrope extends Creature implements FantasticBeing{

    private int strength;
    private int dominationFactor;
    private DominationRank dominationRank;
    private double impetuosity;
    private AgeCategory ageCat;
    private double level;
    
    public Lycanthrope(String name , Gender gender , int age , int magicBar , int strength , int domFactor , double impetuosity) {
        super(name , gender , age , magicBar);
        this.strength = strength;
        this.dominationFactor = domFactor;
        this.impetuosity = impetuosity;
        if (age <= 17) {
            this.ageCat = AgeCategory.YOUNG;
        } if (age >= 18 && age < 30) {
            this.ageCat = AgeCategory.ADULT;
        } if (age >= 30) {
            this.ageCat = AgeCategory.OLD;
        }
        this.level = this.ageCat.getAgeCatNb() + this.getStrength() + this.getDomFactor() + this.getDomRank(); 
    }

    public int getStrength(){
        return strength;
    }

    public AgeCategory getAgeCat(){
        return ageCat;
    }

    public double getLevel(){
        return level;
    }

    public int getDomFactor(){
        return dominationFactor;
    }

    public double getImpuosity(){
        return impetuosity;
    }

    public DominationRank getDomRank(){
        return dominationRank;
    }

    public String show(){
        String str = "Caractéristiques de " + this.name + 
        " : \nSexe : " + this.gender + 
        "\nAge : " + this.age + 
        "\nCatégorie age : " + this.ageCat + 
        "\nBarre de magie : " + this.magicBar + 
        "\nForce : " + this.strength + 
        "\nImpétuosité : " + this.impetuosity + 
        "\nFacteur de domination : " + this.dominationFactor + 
        "\nNiveau : " + this.level;
    }

    public String scream(){
        String str = this.name + "hurle de toutes ses forces !";
        System.out.println(str);
        return str;
    }

    public boolean hearScream(Building building , Lycanthrope lyc2){
        if (building.getCharacters().contains(lyc2) && lyc2.scream() == lyc2.getName() + "hurle de toutes ses forces !") { return true; }
    }

    @Override
    public String beFantastic() {
        updateMagicBar(21);
        String str = this.name + " montre ses crocs !";
        System.out.println(str);
        return str;
    }
}
