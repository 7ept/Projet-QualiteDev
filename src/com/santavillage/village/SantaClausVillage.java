package com.santavillage.village;
import java.util.ArrayList;
import java.util.List;

import com.santavillage.batiment.Building;
import com.santavillage.batiment.PostOffice;
import com.santavillage.batiment.ToyShop;
import com.santavillage.batiment.Workshop;
import com.santavillage.character.*;


public class SantaClausVillage {

    private Santa santaClaus;
    private double maximumSurface;
    private int maximumOccupancy;
    private List<Building> currentBuildings;
    // à faire une liste de createurs et d'humanoïdes

    public SantaClausVillage(Santa santaClaus, double maximumSurface, int maximumOccupancy) {
        this.santaClaus = santaClaus;
        this.maximumSurface = maximumSurface;
        this.maximumOccupancy = maximumOccupancy;
        this.currentBuildings = new ArrayList<>();
    }

    public Santa getSantaClaus() {
        return this.santaClaus;
    }

    public double getMaximumSurface() {
        return this.maximumSurface;
    }

    public int getMaximumOccupancy() {
        return this.maximumOccupancy;
    }

    public List<Building> getCurrentBuildings() {
        return this.currentBuildings;
    }

    public boolean addBuilding(Building b) {
        if (b == null) {
            return false;
        }

        double currentSurface = 0;
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            currentSurface = currentSurface + this.currentBuildings.get(i).getArea();
        }

        if (currentSurface + b.getArea() > this.maximumSurface) {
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
            total = total + this.currentBuildings.get(i).getCharacters().size();
        }
        return total;
    }

    public void showPresentVillagePopulation() {
        System.out.println("Population du village : " + this.getPresentVillagePopulation());
    }

    public void showPopulationInAllBuildings() {
        for (int i = 0; i < this.currentBuildings.size(); i++) {
            this.currentBuildings.get(i).display();
        }
    }

    public static void main(String[] args) {
        Santa santa = new Santa("Père Noël", Gender.Male, 1000, 100);
        Goblin goblin = new Goblin("Mathiew", Gender.Male, 120, 50);
        SantaClausVillage village = new SantaClausVillage(santa, 1000.0, 100);
        village.addBuilding(new Workshop(50.0, 10));
        village.addBuilding(new ToyShop(50.0, 10));
        village.addBuilding(new PostOffice(40.0, 8));


        Simulation simulation = new Simulation(village, 5, 1);
        simulation.startSimulation();

     }
}