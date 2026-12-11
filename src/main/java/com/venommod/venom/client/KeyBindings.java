package com.venommod.venom.client;
import com.venommod.venom.network.MessageKeyAction;
import com.venommod.venom.network.PacketHandler;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;
public class KeyBindings {
    public static final KeyBinding SUIT=new KeyBinding("key.venom.suit",Keyboard.KEY_G,"key.categories.venom");
    public static final KeyBinding TENDRIL=new KeyBinding("key.venom.tendril",Keyboard.KEY_R,"key.categories.venom");
    public static final KeyBinding SPIKES=new KeyBinding("key.venom.spikes",Keyboard.KEY_V,"key.categories.venom");
    public static final KeyBinding BITE=new KeyBinding("key.venom.bite",Keyboard.KEY_B,"key.categories.venom");
    public static final KeyBinding MIND=new KeyBinding("key.venom.mind_control",Keyboard.KEY_N,"key.categories.venom");
    public static final KeyBinding CLIMB=new KeyBinding("key.venom.climb",Keyboard.KEY_LCONTROL,"key.categories.venom");
    public static void register() { ClientRegistry.registerKeyBinding(SUIT); ClientRegistry.registerKeyBinding(TENDRIL); ClientRegistry.registerKeyBinding(SPIKES); ClientRegistry.registerKeyBinding(BITE); ClientRegistry.registerKeyBinding(MIND); ClientRegistry.registerKeyBinding(CLIMB); }
    @SubscribeEvent public void onKey(InputEvent.KeyInputEvent e) { if(SUIT.isPressed())send(0); if(TENDRIL.isPressed())send(1); if(SPIKES.isPressed())send(2); if(BITE.isPressed())send(3); if(MIND.isPressed())send(4); }
    private void send(int action) { PacketHandler.CHANNEL.sendToServer(new MessageKeyAction(action)); }
}
