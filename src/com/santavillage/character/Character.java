package com.santavillage.character;

import com.santavillage.food.FoodType;
import java.util.Objects;

/**
 * Classe abstraite représentant un personnage du village.
 */
public abstract class Character {
    protected final String name;
    protected final Gender gender; 
    protected int age;
    protected int hunger;
    protected int fatigue;
    protected boolean sleepy;
    protected int magicBar;

    /**
     * Crée un personnage avec ses valeurs de base.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge initial (minimum 0)
     * @param magicBar niveau initial de magie
     */
    protected Character(String name , Gender gender , int age , int magicBar){

        this.name = Objects.requireNonNull(name, "Le nom ne doit pas être vide (-_-)");
        this.gender = Objects.requireNonNull(gender, "Le genre ne doit pas être vide (-.-)");
        this.age = Math.max(0,age);
        this.hunger = 20;
        this.fatigue = 10;
        this.sleepy = false;
        this.magicBar = magicBar;

    }
    /**
     * @return le nom du personnage
     */
    public String getName(){
        return name;
    }
    /**
     * @return le genre du personnage
     */
    public Gender getGender(){
        return gender;
    }
    /**
     * @return l'âge du personnage
     */
    public int getAge(){
        return age;
    }
    /**
     * @return le niveau de faim
     */
    public int getHunger(){
        return hunger;
    }
    /**
     * Met à jour le niveau de faim.
     *
     * @param newHunger nouvelle valeur de faim
     * @return la nouvelle faim
     */
    public int setHunger(int newHunger){
        this.hunger = newHunger;
        return this.hunger;
    }
    /**
     * @return le niveau de fatigue
     */
    public int getFatigue(){
        return fatigue;
    }
    /**
     * Met à jour le niveau de fatigue.
     *
     * @param newFatigue nouvelle valeur de fatigue
     * @return la nouvelle fatigue
     */
    public int setFatigue(int newFatigue){
        this.fatigue = newFatigue;
        return this.fatigue;
    }
    /**
     * @return true si le personnage est endormi
     */
    public boolean isSleepy(){
        return sleepy;
    }
    /**
     * @return le niveau de magie
     */
    public int getMagicBar(){
        return magicBar;
    }

    /**
     * @return true si c'est un humanoïde
     */
    public boolean isHumanoid(){
        return false;
    }
    /**
     * @return true si c'est une créature
     */
    public boolean isCreature(){
        return false;
    }
    /**
     * @return message indiquant que le personnage fait un son
     */
    public String makeSound(){
        String str = this.name + " a fait un son !";
        return str;
    }

    /**
     * Déplace le personnage vers un bâtiment.
     *
     * @param buildingName nom du bâtiment
     * @return message de déplacement
     */
    public String move(String buildingName){
        String str = this.name + " se dirige vers " + buildingName;
        return str;
    }

    public String eat(FoodType food){
        String str = "";
        if (this.isSleepy()){
            str = this.name + " est trop fatigué pour manger !";
        } else {
            this.hunger = Math.max(0 , this.hunger - food.getNutritionalValue());
            str = this.name + " a mangé " + food + " , maintenant sa faim est à " + this.hunger;
        }
        return str;
       
    }

    public String goesToRest(boolean isSleeping){

        this.sleepy = isSleeping;
        String str;

        if (isSleeping){
            this.fatigue = Math.max(0 , this.fatigue - 20);
            str = this.name + " se repose...Zzz";
        } else {
            str = this.name + " se remet en activité !!";
        }
        return str;
    }

    public int updateMagicBar(int k){
        this.magicBar += k;
        return this.magicBar;
    }
}
