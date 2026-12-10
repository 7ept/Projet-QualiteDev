package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.PostalElf;
import com.santavillage.character.Worker;

public class PostOffice extends Building implements WorkPlace {

    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    protected boolean canAdmit(Character character) {
        return character.getClass() == PostalElf.class;
    }

    @Override
    public void work() {
        for (Character character : this.getCharacters()) {
            if (character instanceof Worker) {
                Worker worker = (Worker) character;
                String workMessage = worker.work();
                System.out.println(workMessage);
            }
        }
    }
}
