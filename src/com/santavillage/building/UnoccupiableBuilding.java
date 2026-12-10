package com.santavillage.building;

import com.santavillage.character.Character;

/**
 * Bâtiment non occupable par des personnages.
 */
public abstract class UnoccupiableBuilding extends Building {
    /**
     * Crée un bâtiment non occupable de capacité nulle.
     *
     * @param area superficie en m²
     */
    protected UnoccupiableBuilding(double area) {
        super(area, 0);
    }
    
    /**
     * Refuse l'admission de tout personnage.
     *
     * @param character le personnage
     * @return false
     */
    @Override
    protected boolean canAdmit(Character character) {
        return false;
    }
}
