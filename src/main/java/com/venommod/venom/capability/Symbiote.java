package com.venommod.venom.capability;
public class Symbiote implements ISymbiote {
    private BondPhase phase = BondPhase.PHASE_0;
    private SymbioteType type = SymbioteType.NONE;
    private boolean suitActive;
    private int abilityCooldown, mindControlCooldown, retractCooldown;
    private long bondTicks;
    public BondPhase getPhase() { return phase; }
    public void setPhase(BondPhase v) { phase = v == null ? BondPhase.PHASE_0 : v; }
    public SymbioteType getType() { return type; }
    public void setType(SymbioteType v) { type = v == null ? SymbioteType.NONE : v; }
    public boolean isSuitActive() { return suitActive; }
    public void setSuitActive(boolean v) { suitActive = v; }
    public int getAbilityCooldown() { return abilityCooldown; }
    public void setAbilityCooldown(int v) { abilityCooldown = Math.max(0, v); }
    public int getMindControlCooldown() { return mindControlCooldown; }
    public void setMindControlCooldown(int v) { mindControlCooldown = Math.max(0, v); }
    public int getRetractCooldown() { return retractCooldown; }
    public void setRetractCooldown(int v) { retractCooldown = Math.max(0, v); }
    public long getBondTicks() { return bondTicks; }
    public void setBondTicks(long v) { bondTicks = Math.max(0L, v); }
    public void copyFrom(ISymbiote other) {
        if (other == null) return;
        setPhase(other.getPhase()); setType(other.getType()); setSuitActive(other.isSuitActive());
        setAbilityCooldown(other.getAbilityCooldown()); setMindControlCooldown(other.getMindControlCooldown());
        setRetractCooldown(other.getRetractCooldown()); setBondTicks(other.getBondTicks());
    }
}
