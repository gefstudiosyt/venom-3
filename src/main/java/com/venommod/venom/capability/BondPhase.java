package com.venommod.venom.capability;
public enum BondPhase {
    PHASE_0, PHASE_1, PHASE_2, PHASE_3;
    public static BondPhase fromOrdinal(int value) {
        return value < 0 || value >= values().length ? PHASE_0 : values()[value];
    }
}
