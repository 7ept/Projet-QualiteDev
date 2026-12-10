package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.PostalElf;
import com.santavillage.character.Worker;
/**
 * Bureau de poste où travaillent les lutins postiers.
 */
public class PostOffice extends Building implements WorkPlace {

    /**
     * Crée un bureau de poste.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * Autorise uniquement les lutins postiers à entrer.
     *
     * @param character le personnage
     * @return true si c'est un {@link PostalElf}
     */
    @Override
    protected boolean canAdmit(Character character) {
        return character.getClass() == PostalElf.class;
    }
    /**
     * Fait travailler les personnages présents qui implémentent {@link Worker}.
     */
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
