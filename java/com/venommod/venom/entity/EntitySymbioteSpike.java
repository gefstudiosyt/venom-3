package com.venommod.venom.entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
public class EntitySymbioteSpike extends EntityThrowable {
    public EntitySymbioteSpike(World world) { super(world); }
    public EntitySymbioteSpike(World world, EntityLivingBase thrower) { super(world, thrower); }
    @Override protected void onImpact(RayTraceResult hit) {
        if (!world.isRemote && hit.entityHit instanceof EntityLivingBase && hit.entityHit != getThrower())
            hit.entityHit.attackEntityFrom(net.minecraft.util.DamageSource.causeThrownDamage(this, getThrower()), 5F);
        if (!world.isRemote) setDead();
    }
}
