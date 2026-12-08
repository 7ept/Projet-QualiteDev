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

    public int setHunger(int new_H){
        this.hunger = new_H;
        return this.hunger;
    }

    public int getFatigue(){
        return fatigue;
    }

    public int setFatigue(int new_F){
        this.fatigue = new_F;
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
        System.out.println(str);
        return str;
    }

    public String move(String buildingName){
        String str = this.name + " se dirige vers " + buildingName;
        System.out.println(str);
        return str;
    }

    public String eat(FoodType food){
        this.hunger = Math.max(0 , this.hunger - food.getNutritionalValue());
        String str = this.name + " a mangé " + food + " , maintenant sa faim est à " + this.hunger;
        System.out.println(str);
        return str;
    }

    public String goesToRest(boolean Dors){

        this.sleepy = Dors;
        String str;

        if (Dors){
            this.fatigue = Math.max(0 , this.fatigue - 20);
            str = this.name + " se repose...Zzz";
        } else {
            str = this.name + " se remet en activité !!";
        }
        System.out.println(str);
        return str;
    }

    public int updateMagicBar(int k){
        this.magicBar += k;
        return this.magicBar;
    }
}
