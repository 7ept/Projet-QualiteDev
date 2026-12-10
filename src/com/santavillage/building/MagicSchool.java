package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.FantasticBeing;

/**
 * École de magie où les êtres fantastiques font une démonstration.
 */
public class MagicSchool extends Building implements EntertainmentPlace{

    /**
     * Crée une école de magie.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public MagicSchool(double area, int capacity) {
        super(area, capacity);
    }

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
     * Déclenche l'action fantastique des êtres fantastiques présents.
     */
    @Override
    public void entertain() {
        for(Character character : this.getCharacters()) {
            if (character instanceof FantasticBeing) {
                FantasticBeing fantasticBeing = (FantasticBeing) character;
                String fantasticmsg = fantasticBeing.beFantastic();
                System.out.println(fantasticmsg);
            }
        }
    }
}
