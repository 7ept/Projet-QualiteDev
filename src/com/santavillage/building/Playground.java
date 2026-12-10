package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Entertainer;
import com.santavillage.character.FantasticBeing;

/**
 * Aire de jeux ouverte où les personnages peuvent se divertir et faire une démonstration.
 */
public class Playground extends Building implements EntertainmentPlace{

    /**
     * Crée une aire de jeux.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public Playground(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * @return true car l'aire de jeux est ouverte
     */
    @Override
    public boolean isOpen() { return true; }

    /**
     * Autorise tout personnage à entrer.
     *
     * @param character le personnage
     * @return true
     */
    @Override
    protected boolean canAdmit(Character character) {
        return true;
    }

    /**
     * Dégrade la propreté lorsqu'un personnage entre.
     *
     * @param character le personnage admis
     */
    @Override
    protected void onAdmitted(Character character) {
        degradeCleanliness();
    }

    @Override
    public void entertain() {
        for(Character character : this.getCharacters()) {
            if (character instanceof Entertainer) {
                Entertainer entertainer = (Entertainer) character;
                String entertainMsg = entertainer.entertain();
                System.out.println(entertainMsg);
            }
            if (character instanceof FantasticBeing) {
                FantasticBeing fantasticBeing = (FantasticBeing) character;
                String fantasticMsg = fantasticBeing.beFantastic();
                System.out.println(fantasticMsg);
            }
        }
    }
}