package com.venommod.venom.entity;
import com.venommod.venom.capability.*;
import com.venommod.venom.network.PacketHandler;
import com.venommod.venom.network.MessageSyncSymbiote;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
public class EntitySymbiote extends EntityMob {
    private SymbioteType type = SymbioteType.VENOM;
    public EntitySymbiote(World world) { super(world); setSize(0.8F, 1.9F); }
    public void setSymbioteType(SymbioteType value) { type = value == null ? SymbioteType.VENOM : value; }
    public SymbioteType getSymbioteType() { return type; }
    @Override protected void initEntityAI() { tasks.addTask(4, new EntityAIAttackMelee(this, 0.9D, true)); tasks.addTask(7, new EntityAIWander(this, 0.8D)); }
    @Override protected void applyEntityAttributes() {
        super.applyEntityAttributes(); getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(24D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.28D);
        getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(5D);
    }
    @Override public boolean processInteract(EntityPlayer player, EnumHand hand) {
        if (!world.isRemote && player.hasCapability(CapabilityHandler.SYMBIOTE, null)) {
            ISymbiote cap = player.getCapability(CapabilityHandler.SYMBIOTE, null);
            if (cap.getType() == SymbioteType.NONE) {
                cap.setType(type); cap.setPhase(BondPhase.PHASE_1); cap.setBondTicks(0); cap.setSuitActive(false);
                PacketHandler.CHANNEL.sendTo(new MessageSyncSymbiote(cap), (net.minecraft.entity.player.EntityPlayerMP) player);
                setDead(); player.sendMessage(new net.minecraft.util.text.TextComponentString("The symbiote has bonded with you."));
                return true;
            }
        }
        return super.processInteract(player, hand);
    }
}
