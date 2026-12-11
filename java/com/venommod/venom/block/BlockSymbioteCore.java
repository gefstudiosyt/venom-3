package com.venommod.venom.block;
import com.venommod.venom.capability.SymbioteType;
import com.venommod.venom.entity.EntitySymbiote;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
public class BlockSymbioteCore extends Block {
    public BlockSymbioteCore() { super(Material.ROCK); setHardness(4F); setResistance(12F); setHarvestLevel("pickaxe", 2); }
    @Override public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hx, float hy, float hz) {
        if (!world.isRemote) {
            EntitySymbiote symbiote = new EntitySymbiote(world);
            symbiote.setPosition(pos.getX()+0.5D, pos.getY()+1.0D, pos.getZ()+0.5D);
            symbiote.setSymbioteType(SymbioteType.VENOM); world.spawnEntity(symbiote); world.setBlockToAir(pos);
        }
        return true;
    }
}
