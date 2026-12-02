package com.santavillage.batiment;

import com.santavillage.character.Character;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Building {
    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private final List<Character> characters = new ArrayList<>();

    protected Building(double area, int capacity) {
        this.area = area;
        this.capacity = capacity;
        this.cleanliness = Cleanliness.GOOD;
    }


    protected abstract boolean canAdmit(Character character);


    protected void onAdmitted(Character character) { }


    public boolean isOpen() { return false; }


    public final boolean admit(Character character) {
        if (characters.size() >= capacity) return false;
        if (!canAdmit(character)) return false;
        characters.add(character);
        onAdmitted(character);
        return true;
    }

    public boolean remove(Character character) {
        return characters.remove(character);
    }

    public boolean isEmpty() { return characters.isEmpty(); }
    public boolean isDirty() { return cleanliness == Cleanliness.BAD; }


    public boolean maintain() {
        if (!isDirty() || !isEmpty()) return false;
        cleanliness = Cleanliness.GOOD;
        return true;
    }

    public void makeDirty() {
        cleanliness = Cleanliness.BAD;
    }


    protected void degradeCleanliness() {
        if (cleanliness == Cleanliness.GOOD) {
            cleanliness = Cleanliness.FAIR;
        } else if (cleanliness == Cleanliness.FAIR) {
            cleanliness = Cleanliness.BAD;
        }
    }

    public void display() {
        System.out.println(getClass().getSimpleName()
                + " | superficie : " + area + " m²"
                + " | capacité : " + capacity
                + " | ouvert : " + isOpen()
                + " | propreté : " + cleanliness
                + " | présents : " + characters.size());
        for (Character c : characters) {
            System.out.println("  - " + c.getName()
                    + " [" + c.getClass().getSimpleName()
                    + ", " + c.getGender()
                    + ", âge : " + c.getAge()
                    + ", faim : " + c.getHunger()
                    + ", fatigue : " + c.getFatigue()
                    + ", magie : " + c.getMagicBar() + "]");
        }
    }

    public List<Character> getCharacters() {
        return Collections.unmodifiableList(characters);
    }
}
