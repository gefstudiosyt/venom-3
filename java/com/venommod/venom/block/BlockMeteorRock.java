package com.venommod.venom.block;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
public class BlockMeteorRock extends Block {
    public BlockMeteorRock() { super(Material.ROCK); setHardness(3.0F); setResistance(8.0F); setHarvestLevel("pickaxe", 1); }
}
