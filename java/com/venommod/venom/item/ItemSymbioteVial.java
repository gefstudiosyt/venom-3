package com.venommod.venom.item;
import com.venommod.venom.capability.SymbioteType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
public class ItemSymbioteVial extends Item {
    public ItemSymbioteVial() { setMaxStackSize(1); }
    public static void setType(ItemStack stack, SymbioteType type) {
        NBTTagCompound tag = stack.getTagCompound(); if (tag == null) tag = new NBTTagCompound();
        tag.setString("SymbioteType", (type == null ? SymbioteType.VENOM : type).name()); stack.setTagCompound(tag);
    }
    public static SymbioteType getType(ItemStack stack) {
        return stack.hasTagCompound() ? SymbioteType.fromName(stack.getTagCompound().getString("SymbioteType")) : SymbioteType.VENOM;
    }
}
