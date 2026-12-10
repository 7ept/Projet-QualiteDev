package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Worker;
import com.santavillage.character.ChristmasFairy;
import com.santavillage.character.Goblin;

public class Workshop extends Building implements WorkPlace {

    public Workshop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character.getClass() == Goblin.class || character.getClass() == ChristmasFairy.class;
    }

    @Override
    public void work() {
        for (Character character : this.getCharacters()) {
            if (character instanceof Worker) {
                Worker worker = (Worker) character;
                String workMsg = worker.work();
                System.out.println(workMsg);
            }
        }
    }
}
