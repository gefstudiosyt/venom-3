package com.venommod.venom.init;
import com.venommod.venom.MainMod;
import com.venommod.venom.Reference;
import com.venommod.venom.entity.*;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityRegistry;
public final class ModEntities {
    private ModEntities() {}
    public static void register() {
        EntityRegistry.registerModEntity(new ResourceLocation(Reference.MOD_ID,"symbiote"), EntitySymbiote.class, "symbiote", 1, MainMod.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation(Reference.MOD_ID,"tendril"), EntityTendril.class, "tendril", 2, MainMod.instance, 64, 2, true);
        EntityRegistry.registerModEntity(new ResourceLocation(Reference.MOD_ID,"spike"), EntitySymbioteSpike.class, "spike", 3, MainMod.instance, 64, 2, true);
    }
}
