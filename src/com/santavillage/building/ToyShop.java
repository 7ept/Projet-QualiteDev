package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Entertainer;

/**
 * Boutique de jouets réservée aux humanoïdes.
 */
public class ToyShop extends Building implements EntertainmentPlace{
    /**
     * Crée une boutique de jouets.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public ToyShop(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * Autorise uniquement les humanoïdes à entrer.
     *
     * @param character le personnage
     * @return true si c'est un humanoïde
     */
    @Override
    protected boolean canAdmit(Character character) {
        return character.isHumanoid();
    }

    /**
     * Fait animer les amuseurs présents.
     */
    @Override
    public void entertain() {
        for(Character character : this.getCharacters()) {
            if (character instanceof Entertainer) {
                Entertainer entertainer = (Entertainer) character;
                String entertainMsg = entertainer.entertain();
                System.out.println(entertainMsg);
            }
        }
    }
}
