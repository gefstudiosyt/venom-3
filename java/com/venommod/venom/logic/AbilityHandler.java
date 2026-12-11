package com.venommod.venom.logic;

import java.util.List;
import java.util.Random;

import com.venommod.venom.capability.CapabilityHandler;
import com.venommod.venom.capability.ISymbiote;
import com.venommod.venom.capability.SymbioteType;
import com.venommod.venom.config.VenomConfig;
import com.venommod.venom.entity.EntitySymbioteSpike;
import com.venommod.venom.network.MessageSyncSymbiote;
import com.venommod.venom.network.PacketHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.Vec3d;

public final class AbilityHandler {
    private static final Random RANDOM = new Random();

    private AbilityHandler() {}

    public static void handleKeyAction(EntityPlayer player, int action) {
        if (!player.hasCapability(CapabilityHandler.SYMBIOTE, null)) return;
        ISymbiote cap = player.getCapability(CapabilityHandler.SYMBIOTE, null);
        if (cap.getType() == SymbioteType.NONE) return;

        if (action == 5) {
            MindControlHandler.askBondLevel(player);
            return;
        }
        if (action == 6) {
            MindControlHandler.summonSlug(player);
            return;
        }
        if (action == 4) {
            MindControlHandler.controlNearest(player);
            return;
        }
        if (action == 0) {
            if (cap.getRetractCooldown() == 0) {
                cap.setSuitActive(!cap.isSuitActive());
                sync(player, cap);
            }
            return;
        }
        if (!cap.isSuitActive() || cap.getAbilityCooldown() > 0) return;
        if (action == 1) useTendril(player);
        else if (action == 2) useSpikeBurst(player);
        else if (action == 3) useBiteHeal(player);
    }

    private static boolean begin(EntityPlayer player) {
        if (!player.hasCapability(CapabilityHandler.SYMBIOTE, null)) return false;
        ISymbiote cap = player.getCapability(CapabilityHandler.SYMBIOTE, null);
        if (!cap.isSuitActive() || cap.getAbilityCooldown() > 0) return false;
        cap.setAbilityCooldown(VenomConfig.abilities.cooldownTicks);
        sync(player, cap);
        return true;
    }

    private static void sync(EntityPlayer player, ISymbiote cap) {
        if (!player.world.isRemote) {
            PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap),
                    (net.minecraft.entity.player.EntityPlayerMP) player);
        }
    }

    public static void useTendril(EntityPlayer player) {
        if (player.world.isRemote || !begin(player)) return;
        double range = VenomConfig.abilities.tendrilRange;
        List<EntityLivingBase> list = player.world.getEntitiesWithinAABB(
                EntityLivingBase.class, player.getEntityBoundingBox().grow(range));
        for (EntityLivingBase target : list) {
            if (target != player && target.isEntityAlive()) {
                target.attackEntityFrom(DamageSource.causePlayerDamage(player),
                        (float) VenomConfig.abilities.tendrilDamage);
                target.knockBack(player, 0.6F, player.posX - target.posX, player.posZ - target.posZ);
            }
        }
    }

    public static void useSpikeBurst(EntityPlayer player) {
        if (player.world.isRemote || !begin(player)) return;
        Vec3d look = player.getLookVec();
        for (int i = 0; i < VenomConfig.abilities.spikeCount; i++) {
            EntitySymbioteSpike spike = new EntitySymbioteSpike(player.world, player);
            spike.setPosition(player.posX, player.posY + player.getEyeHeight() - 0.15D, player.posZ);
            double spread = 0.18D;
            spike.shoot(look.x + (RANDOM.nextDouble() - 0.5D) * spread,
                    look.y + (RANDOM.nextDouble() - 0.5D) * spread,
                    look.z + (RANDOM.nextDouble() - 0.5D) * spread, 1.5F, 1.0F);
            player.world.spawnEntity(spike);
        }
    }

    public static void useBiteHeal(EntityPlayer player) {
        if (player.world.isRemote || !begin(player)) return;
        player.heal((float) VenomConfig.abilities.biteHeal);
        EntityLivingBase nearest = null;
        double best = 16D;
        for (Entity entity : player.world.getEntitiesWithinAABB(
                EntityLivingBase.class, player.getEntityBoundingBox().grow(4D))) {
            if (entity instanceof EntityLivingBase && entity != player && entity.isEntityAlive()
                    && player.getDistanceSq(entity) < best) {
                best = player.getDistanceSq(entity);
                nearest = (EntityLivingBase) entity;
            }
        }
        if (nearest != null) nearest.attackEntityFrom(DamageSource.causePlayerDamage(player), 3F);
    }
}
