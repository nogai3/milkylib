package com.lighsync.milkylib.wellard.particle.data;

import com.lighsync.milkylib.wellard.particle.math.IParticleMotion;
import com.lighsync.milkylib.wellard.particle.math.MotionTemplates;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

public class CustomParticleData {
    public int maxAge = 40;
    public int textureIndex = 0;
    public boolean hasPhysics = false;

    public float scaleStart = 0.2F, scaleEnd = 0.0F;
    public float alphaStart = 1.0F, alphaEnd = 0.0F;

    public Vector3f colorStart = new Vector3f(1, 1, 1);
    public Vector3f colorEnd = new Vector3f(1, 1, 1);

    public IParticleMotion motionLogic = MotionTemplates.INERTIA;

    public float getAlpha(float ratio) { return Mth.lerp(ratio, alphaStart, alphaEnd); }
    public float getScale(float ratio) { return Mth.lerp(ratio, scaleStart, scaleEnd); }

    public Vector3f getColor(float ratio) {
        return new Vector3f(
            Mth.lerp(ratio, colorStart.x(), colorEnd.x()),
            Mth.lerp(ratio, colorStart.y(), colorEnd.y()),
            Mth.lerp(ratio, colorStart.z(), colorEnd.z())
        );
    }
}