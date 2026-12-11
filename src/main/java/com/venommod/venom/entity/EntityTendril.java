package com.venommod.venom.entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
public class EntityTendril extends EntityThrowable {
    public EntityTendril(World world) { super(world); }
    public EntityTendril(World world, EntityLivingBase thrower) { super(world, thrower); }
    @Override protected void onImpact(RayTraceResult hit) {
        if (!world.isRemote && hit.entityHit instanceof EntityLivingBase && hit.entityHit != getThrower())
            hit.entityHit.attackEntityFrom(net.minecraft.util.DamageSource.causeThrownDamage(this, getThrower()), 6F);
        if (!world.isRemote) setDead();
    }
}
