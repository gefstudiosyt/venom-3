package com.venommod.venom.network;
import com.venommod.venom.MainMod;
import com.venommod.venom.capability.*;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
public class MessageSyncSymbiote implements IMessage {
    private int type, phase, flags, ability, mind, retract;
    private long ticks;
    public MessageSyncSymbiote() {}
    public MessageSyncSymbiote(ISymbiote cap) {
        type = cap.getType().ordinal(); phase = cap.getPhase().ordinal(); flags = cap.isSuitActive() ? 1 : 0;
        ability = cap.getAbilityCooldown(); mind = cap.getMindControlCooldown(); retract = cap.getRetractCooldown(); ticks = cap.getBondTicks();
    }
    @Override public void toBytes(ByteBuf b) { b.writeInt(type); b.writeInt(phase); b.writeInt(flags); b.writeInt(ability); b.writeInt(mind); b.writeInt(retract); b.writeLong(ticks); }
    @Override public void fromBytes(ByteBuf b) { type=b.readInt(); phase=b.readInt(); flags=b.readInt(); ability=b.readInt(); mind=b.readInt(); retract=b.readInt(); ticks=b.readLong(); }
    public static class Handler implements IMessageHandler<MessageSyncSymbiote, IMessage> {
        @Override public IMessage onMessage(final MessageSyncSymbiote msg, final MessageContext ctx) {
            MainMod.proxy.getThreadListener(ctx).addScheduledTask(() -> {
                EntityPlayer player = MainMod.proxy.getPlayer(ctx);
                if (player == null || !player.hasCapability(CapabilityHandler.SYMBIOTE, null)) return;
                ISymbiote cap = player.getCapability(CapabilityHandler.SYMBIOTE, null);
                SymbioteType[] types = SymbioteType.values();
                cap.setType(msg.type >= 0 && msg.type < types.length ? types[msg.type] : SymbioteType.NONE);
                cap.setPhase(BondPhase.fromOrdinal(msg.phase)); cap.setSuitActive((msg.flags & 1) != 0);
                cap.setAbilityCooldown(msg.ability); cap.setMindControlCooldown(msg.mind); cap.setRetractCooldown(msg.retract); cap.setBondTicks(msg.ticks);
            });
            return null;
        }
    }
}
