package com.venommod.venom.logic;
import com.venommod.venom.capability.*;
import com.venommod.venom.config.VenomConfig;
import com.venommod.venom.network.PacketHandler;
import com.venommod.venom.network.MessageSyncSymbiote;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
public final class MindControlHandler {
    private MindControlHandler() {}
    public static void controlNearest(EntityPlayer player) {
        if(player.world.isRemote || !player.hasCapability(CapabilityHandler.SYMBIOTE,null)) return;
        ISymbiote cap=player.getCapability(CapabilityHandler.SYMBIOTE,null);
        if(!cap.isSuitActive() || cap.getMindControlCooldown()>0) return;
        EntityLiving nearest=null; double best=36D;
        for(EntityLivingBase target:player.world.getEntitiesWithinAABB(EntityLivingBase.class,player.getEntityBoundingBox().grow(6D)))
            if(target instanceof EntityLiving && target!=player && target.isEntityAlive() && player.getDistanceSq(target)<best) { best=player.getDistanceSq(target); nearest=(EntityLiving)target; }
        if(nearest==null) { player.sendStatusMessage(new TextComponentString("No suitable target nearby."),true); return; }
        long until=VenomConfig.hive.thrallDurationTicks==0 ? 0L : player.world.getTotalWorldTime()+VenomConfig.hive.thrallDurationTicks;
        ThrallHelper.mark(nearest,player.getUniqueID(),until); nearest.setAttackTarget(null);
        cap.setMindControlCooldown(VenomConfig.hive.mindControlCooldownTicks);
        PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap),(net.minecraft.entity.player.EntityPlayerMP)player);
        player.sendStatusMessage(new TextComponentString("The hive has claimed a thrall."),true);
    }
    @Mod.EventBusSubscriber
    public static class ThrallEvents {
        @SubscribeEvent public static void update(LivingEvent.LivingUpdateEvent event) {
            if(!(event.getEntityLiving() instanceof EntityLiving) || event.getEntityLiving().world.isRemote) return;
            EntityLiving mob=(EntityLiving)event.getEntityLiving();
            if(!ThrallHelper.isThrall(mob)) return;
            java.util.UUID id=ThrallHelper.owner(mob);
            if(id==null) return;
            EntityPlayer owner=mob.world.getPlayerEntityByUUID(id);
            if(owner!=null && owner.getLastAttackedEntity()!=null && owner.getLastAttackedEntity().isEntityAlive()) mob.setAttackTarget(owner.getLastAttackedEntity());
            long end=mob.getEntityData().getLong("VenomThrallUntil");
            if(end>0L && mob.world.getTotalWorldTime()>=end) mob.getEntityData().removeTag("VenomThrallOwner");
        }
    }
}
