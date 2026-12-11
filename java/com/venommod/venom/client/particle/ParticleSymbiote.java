package com.venommod.venom.client.particle;

import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;

public class ParticleSymbiote extends Particle {
    public ParticleSymbiote(World world, double x, double y, double z, double mx, double my, double mz) {
        super(world, x, y, z, mx, my, mz);
        particleRed = 0.04F; particleGreen = 0.04F; particleBlue = 0.05F;
        particleAlpha = 0.9F; particleScale = 0.8F; particleMaxAge = 24;
    }
    @Override public void onUpdate() { super.onUpdate(); motionY += 0.005D; }
}
