package com.santavillage.character;

public enum Hierarchy {
    ALPHA(1),
    BETA(2),
    GAMMA(3),
    DELTA(4),
    EPSILON(5),
    ZETA(6),
    ETA(7),
    THETA(8),
    IOTA(9),
    KAPPA(10),
    LAMBDA(11),
    MU(12), 
    NU(13), 
    XI(14),
    OMICRON(15),
    PI(16),
    RHO(17),
    SIGMA(18),
    TAU(19),
    UPSILON(20),
    PHI(21), 
    CHI(22), 
    PSI(23),
    OMEGA(24);

    private final int level;

    Hierarchy(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean heDominates(Hierarchy other) {
        return other != null && this.level < other.level;
    }

    public Hierarchy inferiorRank() {
        Hierarchy[] values = Hierarchy.values();
        if (this.level >= values.length) {
            return OMEGA;
        }
        return values[this.level];
    }
}