package com.lighsync.milkylib.wellard.particle.math;

import net.minecraft.world.phys.Vec3;

public class MotionTemplates {
    public static final IParticleMotion INERTIA = (pos, base, ratio) -> base;

    public static IParticleMotion blackHole(Vec3 targetPos, double speed) {
        return (currentPos, baseMotion, ageRatio) -> targetPos.subtract(currentPos).normalize().scale(speed);
    }

    public static IParticleMotion vortex(float radius, float speed, float liftSpeed) {
        return (currentPos, baseMotion, ageRatio) -> {
            float angle = ageRatio * speed * 25F;
            double x = Math.cos(angle) * radius;
            double z = Math.sin(angle) * radius;
            return new Vec3(x, liftSpeed, z);
        };
    }

    public static final int ID_INERTIA = 0;
    public static final int ID_BLACKHOLE = 1;
    public static final int ID_VORTEX = 2;

    public static IParticleMotion getById(int id, Vec3 additionalVec, float param1, float param2) {
        return switch (id) {
            case ID_BLACKHOLE -> blackHole(additionalVec, param1);
            case ID_VORTEX ->  vortex(param1, param2, (float) additionalVec.y);
            default -> INERTIA;
        };
    }
}