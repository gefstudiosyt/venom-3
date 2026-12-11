package com.venommod.venom.logic;
import com.venommod.venom.capability.*;
import com.venommod.venom.config.VenomConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
@Mod.EventBusSubscriber
public class HiveMindHandler {
    @SubscribeEvent public static void update(LivingEvent.LivingUpdateEvent event) {
        if(!(event.getEntityLiving() instanceof EntityPlayer)) return;
        EntityPlayer player=(EntityPlayer)event.getEntityLiving();
        if(player.world.isRemote || player.ticksExisted%VenomConfig.hive.alertIntervalTicks!=0 || !player.hasCapability(CapabilityHandler.SYMBIOTE,null)) return;
        ISymbiote cap=player.getCapability(CapabilityHandler.SYMBIOTE,null); if(cap.getType()==SymbioteType.NONE) return;
        double radius=VenomConfig.hive.radius;
        for(Entity entity:player.world.getEntitiesWithinAABB(Entity.class,player.getEntityBoundingBox().grow(radius)))
            if(ThrallHelper.isThrall(entity) && entity instanceof net.minecraft.entity.EntityLivingBase)
                ((net.minecraft.entity.EntityLivingBase)entity).addPotionEffect(new PotionEffect(MobEffects.GLOWING,VenomConfig.hive.glowTicks,0,true,false));
    }
}
