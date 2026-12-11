package com.venommod.venom.capability;
public enum SymbioteType {
    NONE, VENOM, CARNAGE, ANTI_VENOM;
    public static SymbioteType fromName(String value) {
        if (value == null) return NONE;
        try { return valueOf(value.toUpperCase(java.util.Locale.ROOT)); }
        catch (IllegalArgumentException ex) { return NONE; }
    }
}
