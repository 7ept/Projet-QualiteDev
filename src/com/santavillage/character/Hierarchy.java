package com.santavillage.character;
/**
 * Échelle hiérarchique ordonnée du rang 1 (plus élevé) au rang 24 (plus bas).
 */
public enum Hierarchy {
    /** Rang 1. */
    ALPHA(1),
    /** Rang 2. */
    BETA(2),
    /** Rang 3. */
    GAMMA(3),
    /** Rang 4. */
    DELTA(4),
    /** Rang 5. */
    EPSILON(5),
    /** Rang 6. */
    ZETA(6),
    /** Rang 7. */
    ETA(7),
    /** Rang 8. */
    THETA(8),
    /** Rang 9. */
    IOTA(9),
    /** Rang 10. */
    KAPPA(10),
    /** Rang 11. */
    LAMBDA(11),
    /** Rang 12. */
    MU(12),
    /** Rang 13. */
    NU(13),
    /** Rang 14. */
    XI(14),
    /** Rang 15. */
    OMICRON(15),
    /** Rang 16. */
    PI(16),
    /** Rang 17. */
    RHO(17),
    /** Rang 18. */
    SIGMA(18),
    /** Rang 19. */
    TAU(19),
    /** Rang 20. */
    UPSILON(20),
    /** Rang 21. */
    PHI(21), 
    /** Rang 22. */
    CHI(22),
    /** Rang 23. */ 
    PSI(23),
    /** Rang 24 rang le plus bas */
    OMEGA(24);

    private final int level;

    Hierarchy(int level) {
        this.level = level;
    }
    /**
     * @return niveau numérique du rang (1 = le plus haut)
     */
    public int getLevel() {
        return level;
    }
    /**
     * Indique si ce rang domine strictement un autre rang (niveau plus petit).
     *
     * @param other autre rang à comparer
     * @return true si ce rang est supérieur à {@code other}
     */
    public boolean heDominates(Hierarchy other) {
        return other != null && this.level < other.level;
    }
    /**
     * Retourne le rang immédiatement inférieur, ou {@link #OMEGA} si déjà au minimum.
     *
     * @return rang inférieur
     */
    public Hierarchy inferiorRank() {
        Hierarchy[] values = Hierarchy.values();
        if (this.level >= values.length) {
            return OMEGA;
        }
        return values[this.level];
    }
}