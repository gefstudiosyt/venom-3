package com.venommod.venom.logic;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
public final class ThrallHelper {
    private static final String OWNER="VenomThrallOwner", UNTIL="VenomThrallUntil";
    private ThrallHelper() {}
    public static void mark(Entity entity, UUID owner, long until) { NBTTagCompound t=entity.getEntityData(); t.setUniqueId(OWNER,owner); t.setLong(UNTIL,until); }
    public static boolean isThrall(Entity entity) { NBTTagCompound t=entity.getEntityData(); if(!t.hasUniqueId(OWNER)) return false; long end=t.getLong(UNTIL); return end==0L || entity.world.getTotalWorldTime()<end; }
    public static UUID owner(Entity entity) { return entity.getEntityData().hasUniqueId(OWNER) ? entity.getEntityData().getUniqueId(OWNER) : null; }
}
