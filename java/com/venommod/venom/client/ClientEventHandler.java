package com.venommod.venom.client;

import com.venommod.venom.capability.CapabilityHandler;
import com.venommod.venom.capability.ISymbiote;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientEventHandler {
    @SubscribeEvent
    public void wallClimb(LivingEvent.LivingUpdateEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || event.getEntityLiving() != mc.player || !mc.player.world.isRemote) return;
        if (!KeyBindings.CLIMB.isKeyDown() || !mc.player.collidedHorizontally
                || !mc.player.hasCapability(CapabilityHandler.SYMBIOTE, null)) return;

        ISymbiote cap = mc.player.getCapability(CapabilityHandler.SYMBIOTE, null);
        if (cap.isSuitActive()) {
            mc.player.motionY = Math.max(mc.player.motionY, 0.18D);
            mc.player.fallDistance = 0F;
        }
    }
}
