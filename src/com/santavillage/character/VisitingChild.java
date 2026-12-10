package com.santavillage.character;
/**
* Enfant visiteur humanoïde capable de se divertir, avec un gain de magie doublé.
*/ 
public class VisitingChild extends Humanoid implements Entertainer {
 
    /**
     * Crée un enfant visiteur.
     *
     * @param name nom de l'enfant
     * @param gender genre de l'enfant
     * @param age âge initial
     * @param magicBar niveau initial de magie
     */
    public VisitingChild(String name , Gender gender , int age , int magicBar) {
        super(name , gender , age , magicBar);
    }
    /**
     * Double la variation appliquée à la barre de magie avant mise à jour.
     *
     * @param k variation de base de magie
     * @return la nouvelle valeur de magie
     */
    @Override
    public int updateMagicBar(int k) {
        return super.updateMagicBar(2*k); 
    }
    /**
     * Divertit et déclenche un gain de magie doublé via {@link #updateMagicBar(int)}.
     *
     * @return message de divertissement
     */
    @Override
    public String entertain() {
        updateMagicBar(7);
        String str = this.name + " est entrain de s'amuser ! youpi";
        return str;
    }

}