package village;

public class SantaClausVillage {

    SantaClaus santaClaus;
    int maximumSurface;
    int maximumOccupancy;
    list<Buildings> currentBuildings;

    SantaClausVillage(SantaClaus santaClaus, int maximumOccupancy, int maximumSurface) {
        this.santaClaus = santaClaus;
        this.maximumOccupancy = maximumOccupancy;  
        this.maximumSurface = maximumSurface;
    }

    getSantaClaus() {
        return this.santaClaus;
    }

    getMaximumSurface() {
        return this.maximumSurface;
    }

    getMaximumOccupancy() {
        return this.maximumOccupancy;
    }
    getCurrentBuildings() {
        return this.currentBuildings;
    }

    /*getPresentVillagePopulation() {

    }
*/
    addBuilding(Buildings building) {
        if (this.currentBuildings.size() < this.maximumOccupancy) {
            this.currentBuildings.add(building);
        } else {
            System.out.println("Maximum occupancy reached. Cannot add more buildings.");
        }
    }
    removeBuilding(Buildings building) {
        this.currentBuildings.remove(building);
    }
    getPresentVillagePopulation

}