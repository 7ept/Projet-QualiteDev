package com.santavillage.character;

import com.santavillage.food.FoodType;
import java.util.Objects;

public abstract class Character {
    protected final String name;
    protected final Gender gender; 
    protected int age;
    protected int hunger;
    protected int fatigue;
    protected boolean sleepy;
    protected int magicBar;

    protected Character(String name , Gender gender , int age , int magicBar){

        this.name = Objects.requireNonNull(name, "Le nom ne doit pas être vide (-_-)");
        this.gender = Objects.requireNonNull(gender, "Le genre ne doit pas être vide (-.-)");
        this.age = Math.max(0,age);
        this.hunger = 20;
        this.fatigue = 10;
        this.sleepy = false;
        this.magicBar = magicBar;

    }

    public String getName(){
        return name;
    }

    public Gender getGender(){
        return gender;
    }

    public int getAge(){
        return age;
    }

    public int getHunger(){
        return hunger;
    }

    public int setHunger(int newHunger){
        this.hunger = newHunger;
        return this.hunger;
    }

    public int getFatigue(){
        return fatigue;
    }

    public int setFatigue(int newFatigue){
        this.fatigue = newFatigue;
        return this.fatigue;
    }

    public boolean isSleepy(){
        return sleepy;
    }

    public int getMagicBar(){
        return magicBar;
    }


    public boolean isHumanoid(){
        return false;
    }

    public boolean isCreature(){
        return false;
    }
    public String makeSound(){
        String str = this.name + " a fait un son !";
        return str;
    }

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
