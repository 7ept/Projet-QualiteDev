package com.santavillage.building;

import com.santavillage.character.Character;
import com.santavillage.character.Gender;
/**
 * Chalet dortoir réservé aux humanoïdes de même genre.
 */
public class DormitoryChalet extends Building implements RestPlace{

    /**
     * Crée un chalet dortoir.
     *
     * @param area superficie en m²
     * @param capacity capacité max
     */
    public DormitoryChalet(double area, int capacity) {
        super(area, capacity);
    }

    /**
     * Autorise uniquement les humanoïdes ayant le même genre que les occupants déjà présents.
     *
     * @param character le personnage
     * @return true si admis
     */
    @Override
    protected boolean canAdmit(Character character) {

        if (!(character.isHumanoid())) return false;

        if (!getCharacters().isEmpty()) {
            Gender occupantsGender = getCharacters().get(0).getGender();
            return character.getGender() == occupantsGender;
        }
        return true;
    }
    /**
     * Fait reposer tous les personnages présents.
     */
    @Override
    public void rest() {
        for (Character character : getCharacters()) {
            String restMsg = character.goesToRest(true);
            System.out.println(restMsg);
        }
    }
}
