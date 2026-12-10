package com.santavillage.character;
import java.util.Random;
public class MischievousGoblin extends Goblin {
    
    private static final double EVOLUTION_PROBABILITY = 0.15;

    public MischievousGoblin(String name, Gender gender, int age, int magicBar) {
        super(name, gender, age, magicBar);
    }

    public static MischievousGoblin tryEvolve(Goblin goblin, Random random) {
        if (goblin == null || goblin instanceof MischievousGoblin || random == null) {
            return null;
        }
        if (random.nextDouble() < EVOLUTION_PROBABILITY) {
            MischievousGoblin evolved = new MischievousGoblin(
                    goblin.getName(),
                    goblin.getGender(),
                    goblin.getAge(),
                    goblin.getMagicBar()
            );
            evolved.setHunger(goblin.getHunger());
            evolved.setFatigue(goblin.getFatigue());
            return evolved;
        }
        return null;
    }

}
