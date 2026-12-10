package com.santavillage.character;

/**
 * Catégories d'âge associées à un seuil numérique.
 */
public enum AgeCategory {
    /** Jeune. */
    YOUNG(17),
    /** Adulte. */
    ADULT(25), 
    /** Âgé. */
    OLD(40);

    private final int ageCategoryValue;

    AgeCategory(int ageCategoryValue){
        this.ageCategoryValue = ageCategoryValue;
    }
    /**
     * @return valeur seuil de la catégorie
     */
    public int getAgeCategoryValue(){
        return ageCategoryValue;
    }
}