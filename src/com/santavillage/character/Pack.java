package com.santavillage.character;

import java.util.ArrayList;
import java.util.List;

public class Pack {


    private String name;
    private List<Lycanthrope> members;
    private Lycanthrope alphaMale;
    private Lycanthrope alphaFemale;

    public Pack(String name, List<Lycanthrope> members) {
        this.name = name;
        this.members = new ArrayList<>(members);
        for (Lycanthrope l : this.members) {
            l.setPack(this);
        }
        createAlphaCouple();
    }

    public void addMember(Lycanthrope l) {
        if (!this.members.contains(l)) {
            this.members.add(l);
            l.setPack(this);
            l.setDomRank(Hierarchy.OMEGA);
        }
    }

    public void removeMember(Lycanthrope l) {
        if (this.members.remove(l)) {
            l.setPack(null);
            l.setDomRank(null);
        }
    }

    public void packScream() {
        for (Lycanthrope l : members) {
            l.scream(Howls.PACK_BELONGING);
        }
    }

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

    public String getName() { return name; }

    public Lycanthrope getAlphaMale() { return alphaMale; }

    public Lycanthrope getAlphaFemale() { return alphaFemale; }

    public List<Lycanthrope> getMembers() { return members; }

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
