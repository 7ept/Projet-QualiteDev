package com.santavillage.character;

import java.util.ArrayList;
import java.util.List;

/**
 * Meute de lycanthropes gérant ses membres, sa hiérarchie et le couple alpha.
 */
public class Pack {


    private String name;
    private List<Lycanthrope> members;
    private Lycanthrope alphaMale;
    private Lycanthrope alphaFemale;

    /**
     * Crée une meute, rattache les membres initiaux et désigne le couple alpha.
     *
     * @param name nom de la meute
     * @param members liste initiale de lycanthropes
     */
    public Pack(String name, List<Lycanthrope> members) {
        this.name = name;
        this.members = new ArrayList<>(members);
        for (Lycanthrope l : this.members) {
            l.setPack(this);
        }
        createAlphaCouple();
    }
    /**
     * Ajoute un membre à la meute avec le rang {@link Hierarchy#OMEGA}.
     *
     * @param l lycanthrope à ajouter
     */
    public void addMember(Lycanthrope l) {
        if (!this.members.contains(l)) {
            this.members.add(l);
            l.setPack(this);
            l.setDomRank(Hierarchy.OMEGA);
        }
    }
    /**
     * Retire un membre de la meute et réinitialise son rattachement.
     *
     * @param l lycanthrope à retirer
     */
    public void removeMember(Lycanthrope l) {
        if (this.members.remove(l)) {
            l.setPack(null);
            l.setDomRank(null);
        }
    }
    /**
     * Fait pousser un hurlement d'appartenance à tous les membres de la meute.
     */
    public void packScream() {
        for (Lycanthrope l : members) {
            l.scream(Howls.PACK_BELONGING);
        }
    }
    /**
     * Sélectionne le mâle et la femelle alpha adultes selon la force et met à jour leur rang.
     */
    public void createAlphaCouple() {
        for (Lycanthrope l : members) {
            if (l.getAgeCat() == AgeCategory.ADULT) {
                if (l.getGender() == Gender.MALE && (alphaMale == null || l.getStrength() > alphaMale.getStrength())) {
                    alphaMale = l;
                } else if (l.getGender() == Gender.FEMALE && (alphaFemale == null || l.getStrength() > alphaFemale.getStrength())) {
                    alphaFemale = l;
                }
            }
        }
        if (alphaMale != null) {
            alphaMale.setDomRank(Hierarchy.ALPHA);
        }
        if (alphaFemale != null) {
            alphaFemale.setDomRank(Hierarchy.ALPHA);
        }
    }
    /**
     * Installe un nouveau mâle alpha, rétrograde l'ancien couple et met à jour la femelle alpha.
     *
     * @param winner lycanthrope victorieux devenant alpha
     */
    public void changeAlphaMale(Lycanthrope winner) {
        Hierarchy oldRank = winner.getDomRank();
        if (alphaMale != null) {
            alphaMale.setDomRank(oldRank);
        }
        if (alphaFemale != null) {
            alphaFemale.setDomRank(oldRank);
        }
        alphaMale = winner;
        alphaMale.setDomRank(Hierarchy.ALPHA);

        alphaFemale = null;
        for (Lycanthrope l : members) {
            if (l.getGender() == Gender.FEMALE && l.getAgeCat() == AgeCategory.ADULT) {
                if (alphaFemale == null || l.getLevel() > alphaFemale.getLevel()) {
                    alphaFemale = l;
                }
            }
        }
        if (alphaFemale != null) {
            alphaFemale.setDomRank(Hierarchy.ALPHA);
        }
    }
    /**
     * @return le nom de la meute
     */
    public String getName() { return name; }

    /**
     * @return le mâle alpha actuel
     */
    public Lycanthrope getAlphaMale() { return alphaMale; }

    /**
     * @return la femelle alpha actuelle
     */
    public Lycanthrope getAlphaFemale() { return alphaFemale; }

    /**
     * @return la liste des membres de la meute
     */
    public List<Lycanthrope> getMembers() { return members; }

    /**
     * Affiche les informations de chaque membre, l'effectif et le couple alpha.
     */
    public void showPackInfo() {
        for (Lycanthrope l : members) {
            l.show();
        }
        System.out.println("Number of members: " + members.size());
        if (alphaMale != null) {
            System.out.println("Alpha: " + alphaMale.getName());
        } 
        if (alphaFemale != null) {
            System.out.println("Alphette: " + alphaFemale.getName());
        }
       
    }
}
