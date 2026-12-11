package com.venommod.venom.logic;

import com.venommod.venom.capability.BondPhase;
import com.venommod.venom.capability.CapabilityHandler;
import com.venommod.venom.capability.ISymbiote;
import com.venommod.venom.capability.SymbioteType;
import com.venommod.venom.config.VenomConfig;
import com.venommod.venom.network.MessageSyncSymbiote;
import com.venommod.venom.network.PacketHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class SymbioteManager {
    @SubscribeEvent
    public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        if (player.world.isRemote || !player.hasCapability(CapabilityHandler.SYMBIOTE, null)) return;

        ISymbiote cap = player.getCapability(CapabilityHandler.SYMBIOTE, null);
        if (cap.getAbilityCooldown() > 0) cap.setAbilityCooldown(cap.getAbilityCooldown() - 1);
        if (cap.getMindControlCooldown() > 0) cap.setMindControlCooldown(cap.getMindControlCooldown() - 1);
        if (cap.getRetractCooldown() > 0) cap.setRetractCooldown(cap.getRetractCooldown() - 1);
        if (cap.getType() == SymbioteType.NONE) return;

        cap.setBondTicks(cap.getBondTicks() + 1);
        BondPhase oldPhase = cap.getPhase();
        BondPhase earnedPhase = BondProgression.phaseForTicks(cap.getBondTicks());
        if (earnedPhase.ordinal() > cap.getPhase().ordinal()) {
            cap.setPhase(earnedPhase);
        }

        int level = cap.getPhase().ordinal();
        if (cap.isSuitActive() && player.ticksExisted % 20 == 0) {
            player.addExhaustion((float) VenomConfig.bond.exhaustionPerSecond);
        }

        // Existing early healing stays at Phase 3; later milestones add timed symbiote perks.
        if (level >= 3 && player.ticksExisted % VenomConfig.bond.regenIntervalTicks == 0) {
            player.heal(1.0F);
        }
        if (player.ticksExisted % 80 == 0) {
            if (level >= 2) player.addPotionEffect(new PotionEffect(MobEffects.NIGHT_VISION, 240, 0, true, false));
            if (level >= 4) player.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 100, 0, true, false));
            if (level >= 6) player.addPotionEffect(new PotionEffect(MobEffects.SPEED, 100, 0, true, false));
            if (level >= 8) player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 100, 0, true, false));
            if (level >= 10) player.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 100, 0, true, false));
        }

        if (oldPhase != cap.getPhase()) {
            player.sendMessage(new TextComponentString("§5[Venom] §fBond evolved to Phase "
                    + cap.getPhase().ordinal() + " / 10."));
        }

        if (oldPhase != cap.getPhase() || player.ticksExisted % 40 == 0) {
            PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap),
                    (net.minecraft.entity.player.EntityPlayerMP) player);
        }

        if (VenomConfig.bond.whispers
                && player.ticksExisted % VenomConfig.bond.whisperIntervalTicks == 0) {
            player.sendStatusMessage(new TextComponentString("...we are hungry..."), true);
        }
    }
}
