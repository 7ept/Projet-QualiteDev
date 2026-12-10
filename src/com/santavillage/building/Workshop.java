package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Worker;
import com.santavillage.character.ChristmasFairy;
import com.santavillage.character.Goblin;

/**
 * Atelier où travaillent les lutins farceurs et fées de Noël.
 */
public class Workshop extends Building implements WorkPlace {

    /**
     * Crée un atelier.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public Workshop(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * Autorise uniquement les lutins ({@link Goblin}) et les fées de Noël ({@link ChristmasFairy}).
     *
     * @param character le personnage
     * @return true si admis
     */
    @Override
    protected boolean canAdmit(Character character) {
        return character.getClass() == Goblin.class || character.getClass() == ChristmasFairy.class;
    }
    /**
     * Fait travailler les personnages présents qui implémentent {@link Worker}.
     */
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
