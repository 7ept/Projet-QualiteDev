package com.santavillage.batiment;

public class SantaClausHouse extends UnoccupiableBuilding {

    private static final SantaClausHouse INSTANCE = new SantaClausHouse();

    private SantaClausHouse() {
        super(80.0);
    }

    public static SantaClausHouse getInstance() {
        return INSTANCE;
    }
}
