package com.lighsync.milkylib.wellard.particle.math;

import net.minecraft.world.phys.Vec3;

@FunctionalInterface
public interface IParticleMotion {
    Vec3 getVelocity(Vec3 currentPos, Vec3 baseMotion, float ageRatio);
}