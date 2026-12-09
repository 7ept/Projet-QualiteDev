package com.santavillage.character;
import java.util.Random;
import com.santavillage.batiment.*;
public class Lycanthrope extends Creature implements FantasticBeing{

    private Pack pack;
    private int strength;
    private int dominationFactor;
    private Hierarchy dominationRank;
    private int impetuosity;
    private AgeCategory ageCat;
    private int level;
    private boolean isTransformed = false;
    private boolean lostAlphaChallenge;
    
    public Lycanthrope(String name , Gender gender , int age , int magicBar , int strength , int domFactor , int impetuosity , Hierarchy dominationRank) {
        super(name , gender , age , magicBar);
        this.strength = strength;
        this.dominationFactor = domFactor;
        this.impetuosity = impetuosity;
        this.dominationRank = dominationRank;
        if (age <= 17) {
            this.ageCat = AgeCategory.YOUNG;
        } if (age >= 18 && age < 30) {
            this.ageCat = AgeCategory.ADULT;
        } if (age >= 30) {
            this.ageCat = AgeCategory.OLD;
        }
        this.level = this.ageCat.getAgeCatNb() + this.getStrength() + this.getDomFactor() + (dominationRank.getLevel() * this.getImpetuosity()); 
    }

    public int getStrength(){
        return strength;
    }

    public AgeCategory getAgeCat(){
        return ageCat;
    }

    public int getLevel(){
        return level;
    }

    public int getDomFactor(){
        return dominationFactor;
    }

    public int getImpetuosity(){
        return impetuosity;
    }

    public Hierarchy getDomRank(){
        return dominationRank;
    }

    public Pack setPack(Pack pack2){
        this.pack = pack2;
        return this.pack;
    }

    public Hierarchy setDomRank(Hierarchy dominationRank){
        this.dominationRank = dominationRank;
        return this.dominationRank;
    }

    public boolean isLone(){
        return pack == null;
    }

    public void loseAlphaChallenge(){
        if(dominationRank != null){
            lostAlphaChallenge = true;
        }
    }

    public boolean canBecomeLone(){
        return pack != null && (dominationRank == Hierarchy.OMEGA || lostAlphaChallenge);
    }

    public boolean becomeLone(){
        if (!canBecomeLone()) return false;
        pack.removeMember(this);
        this.pack = null;
        this.dominationRank = null;
        this.lostAlphaChallenge = false;
        System.out.println(name + "devient solitaire");
        return true;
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
        System.out.println(str);
        return str;
    }

    public String scream(){
        String str = this.name + " hurle de toutes ses forces !";
        System.out.println(str);
        return str;
    }

    public boolean hearScream(Building building , Lycanthrope lyc2){
        if (building.getCharacters().contains(lyc2) && lyc2.scream() == lyc2.getName() + "hurle de toutes ses forces !") { 
            return true; 
        } else {
                return false;
        }
    }

    public String transform(){
        Random rng = new Random();
        boolean wasAlphaMale = this.dominationRank == Hierarchy.ALPHA && this.gender == Gender.Male;
        String str = this.name + " se transforme en humain !";
        this.isTransformed = true;
        int chancesToLeavePack = Math.max(10,80- this.level);
        boolean wasAlphaFemale = this.dominationRank == Hierarchy.ALPHA && this.gender == Gender.Female;
        
        
        if (this.pack != null && rng.nextInt(100) < chancesToLeavePack) {
            this.pack.removeMember(this);
            if (wasAlphaMale||wasAlphaFemale) {
               this.pack.createAlphaCouple();
            }
        }
        return str;
    }

    public boolean tryDomination(Lycanthrope cible){
        if(this.dominationRank == null || cible.dominationRank == null){
            return false;
        }
        boolean alphaChallenge = cible.dominationRank == Hierarchy.ALPHA && cible.gender == Gender.Male && this.gender == Gender.Male && this.pack == cible.pack;
        int strengthAgresseur = this.impetuosity * this.strength;
        int strengthVictime = cible.strength;
        if (strengthAgresseur >= strengthVictime && !(cible.gender == Gender.Female && cible.dominationRank == Hierarchy.ALPHA)) {
            if (this.level > cible.level || cible.dominationRank == Hierarchy.OMEGA) {
                this.dominationFactor += 8;
                cible.dominationFactor -= 9;
                if (!this.dominationRank.heDominates(cible.dominationRank)) {
                    Hierarchy temp = cible.dominationRank;
                    cible.setDomRank(this.dominationRank);
                    this.setDomRank(temp);
                } 
                return true;
            } else {
                cible.becomeAgressive(this);
                if (alphaChallenge) loseAlphaChallenge();
                return false;
            }
        }
        if (alphaChallenge) loseAlphaChallenge();
        return false;
    }

    public boolean becomeAgressive(Lycanthrope cible){
        this.dominationFactor += 8;
        cible.dominationFactor -= 9;
        return true;
    }

    @Override
    public String beFantastic() {
        updateMagicBar(21);
        String str = this.name + " montre ses crocs !";
        System.out.println(str);
        return str;
    }
}
