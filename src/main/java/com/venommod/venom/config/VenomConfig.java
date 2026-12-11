package com.venommod.venom.config;

import com.venommod.venom.Reference;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = Reference.MOD_ID, name = "venom")
public class VenomConfig {
    public static Meteor meteor = new Meteor();
    public static Bond bond = new Bond();
    public static Weakness weakness = new Weakness();
    public static Abilities abilities = new Abilities();
    public static Hive hive = new Hive();

    public static class Meteor {
        @Config.Comment("Enable natural meteor craters in the Overworld.") public boolean enabled = true;
        @Config.RangeInt(min=1,max=100000) public int chunkRarity = 150;
        @Config.RangeInt(min=3,max=16) public int minCraterRadius = 4;
        @Config.RangeInt(min=3,max=16) public int maxCraterRadius = 7;
        @Config.RangeInt(min=0,max=5000) public int minDistanceFromSpawn = 64;
    }
    public static class Bond {
        @Config.RangeInt(min=20,max=1728000) public int ticksForPhase2 = 12000;
        @Config.RangeInt(min=20,max=1728000) public int ticksForPhase3 = 36000;
        @Config.RangeDouble(min=0,max=4) public double exhaustionPerSecond = 0.15D;
        public boolean whispers = true;
        @Config.RangeInt(min=100,max=72000) public int whisperIntervalTicks = 2400;
        @Config.RangeInt(min=5,max=1200) public int regenIntervalTicks = 40;
    }
    public static class Weakness {
        @Config.RangeDouble(min=1,max=10) public double fireDamageMultiplier = 1.75D;
        public boolean fireRetractsSuit = true;
        @Config.RangeInt(min=20,max=24000) public int retractLockTicks = 200;
    }
    public static class Abilities {
        @Config.RangeDouble(min=1,max=16) public double tendrilRange = 5.0D;
        @Config.RangeDouble(min=0.5,max=100) public double tendrilDamage = 6.0D;
        @Config.RangeDouble(min=0.5,max=100) public double spikeDamage = 5.0D;
        @Config.RangeInt(min=1,max=64) public int spikeCount = 12;
        @Config.RangeDouble(min=0.5,max=40) public double biteHeal = 4.0D;
        @Config.RangeInt(min=0,max=2400) public int cooldownTicks = 40;
    }
    public static class Hive {
        @Config.RangeInt(min=4,max=128) public int radius = 32;
        @Config.RangeInt(min=20,max=1200) public int glowTicks = 100;
        @Config.RangeInt(min=20,max=1200) public int alertIntervalTicks = 100;
        @Config.RangeInt(min=0,max=1728000) public int thrallDurationTicks = 6000;
        @Config.RangeInt(min=0,max=72000) public int mindControlCooldownTicks = 600;
    }
    @Mod.EventBusSubscriber(modid = Reference.MOD_ID)
    public static class Sync {
        @SubscribeEvent public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if (Reference.MOD_ID.equals(event.getModID())) ConfigManager.sync(Reference.MOD_ID, Config.Type.INSTANCE);
        }
    }
}
