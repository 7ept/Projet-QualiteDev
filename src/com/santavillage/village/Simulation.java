package com.santavillage.village;
import com.santavillage.batiment.*;
import java.util.Scanner;
import com.santavillage.character.*;

public class Simulation {
    private final SantaClausVillage village;
    private final int actionsPerRound;
    private final int autoEvent;
    private int currentRound;
    private int remainingActions;
    private boolean gameOver;


     public Simulation(SantaClausVillage village, int actionsPerRound, int autoEvent) {
        this.village = village;
        this.actionsPerRound = actionsPerRound;
        this.autoEvent = autoEvent;
        this.currentRound = 0;
        this.remainingActions = actionsPerRound;
        this.gameOver = false;
    }

    public void startSimulation() {
        Scanner scanner = new Scanner(System.in);
        
        while (!gameOver){
            this.currentRound++;
            this.remainingActions = actionsPerRound;
            System.out.println("\n ==== Tour" + this.currentRound + " ====");
            runAutomaticEvent();
            
            this.village.showPopulationInAllBuildings();
            this.village.showPresentVillagePopulation();

            runPlayerTurn(scanner);


            checkGameOverConditions();
        }
        scanner.close();
        System.out.println("Fin de la simulation au tour " + this.currentRound + ". Merci d'avoir joué !");
    }

    private void runAutomaticEvent() {
        for (int i = 0; i < this.autoEvent; i++) {
            System.out.println("Événement automatique " + (i + 1) + " exécuté.");
        }

    }
    private void runPlayerTurn(Scanner scanner) {
        while(this.remainingActions > 0 && !gameOver) {
            System.out.println("\n === Tour Père Noël (" + this.remainingActions + " actions restantes)" + " Nombre de round : " + this.currentRound + " ===");
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Entretenir un bâtiment (sale ET vide)");
            System.out.println("3. Déplacer un personnage");
            System.out.println("0. Terminer le tour");
            System.out.print("\nChoix : ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                for (int i = 0; i < this.village.getCurrentBuildings().size(); i++) {
                    
                     System.out.println((i + 1) + ". " + this.village.getCurrentBuildings().get(i).getClass().getSimpleName());
                }
            
                System.out.print("\nChoisissez un bâtiment à examiner : ");

                int buildingChoice = scanner.nextInt();
                if (buildingChoice < 1 || buildingChoice > this.village.getCurrentBuildings().size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }
                this.village.getCurrentBuildings().get(buildingChoice - 1).display();
                this.remainingActions--;
            } 
            
            else if (choice == 2) {
                for (int i = 0; i < this.village.getCurrentBuildings().size(); i++) {
                    System.out.println((i + 1) + ". " + this.village.getCurrentBuildings().get(i).getClass().getSimpleName());
                }
                System.out.print("\nChoisissez un bâtiment à entretenir : ");
                int buildingChoice = scanner.nextInt();
                if (buildingChoice < 1 || buildingChoice > this.village.getCurrentBuildings().size()) {
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    continue;
                }
                Building selectedBuilding = this.village.getCurrentBuildings().get(buildingChoice - 1);
                if (selectedBuilding.isDirty() && selectedBuilding.isEmpty()) {
                    selectedBuilding.maintain();
                    System.out.println(selectedBuilding.getClass().getSimpleName() + " a été entretenu.");
                } else {
                    System.out.println("Le bâtiment doit être sale ET vide pour être entretenu.");
                }
                this.remainingActions--;
            } 
            else if (choice == 3) {
                

            if (choice < 0 || choice > 3) {
                System.out.println("Choix invalide. Veuillez réessayer.");
                continue;
            }
            this.remainingActions--;
        }
    }

    }

    private void checkGameOverConditions() {
        //Recupérer la magie totale du village(ClockTower)
        //Si magie totale >= seulVictoire, alors tourner du père noel, this.gameOver = true;
        //Si magie totale <= seulDefaite, alors defaite, this.gameOver = true;
    }
}
