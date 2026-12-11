package com.venommod.venom.logic;
import com.venommod.venom.capability.*;
import com.venommod.venom.config.VenomConfig;
import com.venommod.venom.network.PacketHandler;
import com.venommod.venom.network.MessageSyncSymbiote;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
@Mod.EventBusSubscriber
public class SymbioteManager {
    @SubscribeEvent public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) return;
        EntityPlayer player=(EntityPlayer)event.getEntityLiving();
        if(player.world.isRemote || !player.hasCapability(CapabilityHandler.SYMBIOTE,null)) return;
        ISymbiote cap=player.getCapability(CapabilityHandler.SYMBIOTE,null);
        if(cap.getAbilityCooldown()>0) cap.setAbilityCooldown(cap.getAbilityCooldown()-1);
        if(cap.getMindControlCooldown()>0) cap.setMindControlCooldown(cap.getMindControlCooldown()-1);
        if(cap.getRetractCooldown()>0) cap.setRetractCooldown(cap.getRetractCooldown()-1);
        if(cap.getType()==SymbioteType.NONE) return;
        cap.setBondTicks(cap.getBondTicks()+1);
        BondPhase old=cap.getPhase();
        if(cap.getBondTicks()>=VenomConfig.bond.ticksForPhase3) cap.setPhase(BondPhase.PHASE_3);
        else if(cap.getBondTicks()>=VenomConfig.bond.ticksForPhase2) cap.setPhase(BondPhase.PHASE_2);
        else if(old==BondPhase.PHASE_0) cap.setPhase(BondPhase.PHASE_1);
        if(cap.isSuitActive() && player.ticksExisted%20==0) player.addExhaustion((float)VenomConfig.bond.exhaustionPerSecond);
        if(cap.getPhase()==BondPhase.PHASE_3 && player.ticksExisted%VenomConfig.bond.regenIntervalTicks==0) player.heal(1F);
        if(old!=cap.getPhase()) player.sendStatusMessage(new TextComponentString("Symbiote bond: "+cap.getPhase().name()),true);
        if(old!=cap.getPhase() || player.ticksExisted%40==0) PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap),(net.minecraft.entity.player.EntityPlayerMP)player);
        if(VenomConfig.bond.whispers && player.ticksExisted%VenomConfig.bond.whisperIntervalTicks==0) player.sendStatusMessage(new TextComponentString("...we are hungry..."),true);
    }
}
