package com.santavillage.batiment;

import com.santavillage.character.Character;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ClockTower extends UnoccupiableBuilding {

    private static final ClockTower INSTANCE = new ClockTower();

    private ClockTower() {
        super(15.0);
    }

    public static ClockTower getInstance() {
        return INSTANCE;
    }


    public int computeTotalMagic(List<Building> buildings) {
        int total = 0;
        for (Building building : buildings) {
            for (Character character : building.getCharacters()) {
                total += character.getMagicBar();
            }
        }
        return total;
    }

    public String getTime() {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    @Override
    public void display() {
        super.display();
        System.out.println("  Il est " + getTime());
    }
}

