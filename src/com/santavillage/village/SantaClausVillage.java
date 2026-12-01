package com.santavillage.village;
import java.util.ArrayList;

import com.santavillage.character.Santa;

public class SantaClausVillage {

    private Santa santaClaus;
    private int maximumSurface;
    private int maximumOccupancy;
    private ArrayList<Building> currentBuildings;

    public SantaClausVillage(Santa santaClaus, int maximumSurface, int maximumOccupancy) {
        this.santaClaus = santaClaus;
        this.maximumSurface = maximumSurface;
        this.maximumOccupancy = maximumOccupancy;
        this.currentBuildings = new ArrayList<Building>();
    }

    public Santa getSantaClaus() {
        return this.santaClaus;
    }

    public int getMaximumSurface() {
        return this.maximumSurface;
    }

    public int getMaximumOccupancy() {
        return this.maximumOccupancy;
    }

    public ArrayList<Building> getCurrentBuildings() {
        return this.currentBuildings;
    }

    public boolean addBuilding(Building b) {
        if (b == null) {
            return false;
        }

        int currentSurface = 0;
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            currentSurface = currentSurface + this.currentBuildings.get(i).getSurface();
        }

        if (currentSurface + b.getSurface() > this.maximumSurface) {
            return false;
        }

        this.currentBuildings.add(b);
        return true;
    }

    public boolean removeBuilding(Building b) {
        return this.currentBuildings.remove(b);
    }

    public int getPresentVillagePopulation() {
        int total = 0;
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            total = total + this.currentBuildings.get(i).getOccupancy();
        }
        return total;
    }

    public void showPresentVillagePopulation() {
        System.out.println("Population du village : " + this.getPresentVillagePopulation());
    }

    public void showPopulationInAllBuildings() {
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            this.currentBuildings.get(i).showCharacteristics();
        }
    }

    public int getMaximumOccupancy() {
        return this.maximumOccupancy;
    }

    public int getMaximumSurface() {
        return this.maximumSurface;
    }

    public void startSimulation() {
        System.out.println("Simulation du village du Père Noël :");
        System.out.println("Surface maximale : " + this.maximumSurface);
        System.out.println("Capacité maximale : " + this.maximumOccupancy);
        System.out.println("Population actuelle : " + this.getPresentVillagePopulation());
        System.out.println("Bâtiments actuels :");
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            this.currentBuildings.get(i).showCharacteristics();
        }
    }
}