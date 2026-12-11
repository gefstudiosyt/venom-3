package com.venommod.venom.logic;
import com.venommod.venom.capability.*;
import com.venommod.venom.config.VenomConfig;
import com.venommod.venom.network.PacketHandler;
import com.venommod.venom.network.MessageSyncSymbiote;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
@Mod.EventBusSubscriber
public class WeaknessHandler {
    @SubscribeEvent public static void onHurt(LivingHurtEvent event) {
        if(!(event.getEntityLiving() instanceof EntityPlayer)) return;
        EntityPlayer player=(EntityPlayer)event.getEntityLiving();
        if(player.world.isRemote || !player.hasCapability(CapabilityHandler.SYMBIOTE,null)) return;
        ISymbiote cap=player.getCapability(CapabilityHandler.SYMBIOTE,null);
        if(cap.getType()==SymbioteType.NONE || !event.getSource().isFireDamage()) return;
        if(cap.getPhase().ordinal()>=2) event.setAmount(event.getAmount()*(float)VenomConfig.weakness.fireDamageMultiplier);
        if(VenomConfig.weakness.fireRetractsSuit && cap.isSuitActive()) {
            cap.setSuitActive(false); cap.setRetractCooldown(VenomConfig.weakness.retractLockTicks);
            PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap),(net.minecraft.entity.player.EntityPlayerMP)player);
            player.sendStatusMessage(new TextComponentString("The symbiote recoils from the fire!"),true);
        }
    }
}
