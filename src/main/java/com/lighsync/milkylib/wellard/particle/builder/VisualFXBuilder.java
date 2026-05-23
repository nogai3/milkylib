package com.lighsync.milkylib.wellard.particle.builder;

import com.lighsync.milkylib.wellard.particle.data.CustomParticleData;
import com.lighsync.milkylib.wellard.particle.engine.ParticleEngine;
import com.lighsync.milkylib.wellard.particle.math.IParticleMotion;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class VisualFXBuilder {
    private final SimpleParticleType type;
    private final CustomParticleData data = new CustomParticleData();
    private Vec3 origin = Vec3.ZERO;
    private Vec3 speed = Vec3.ZERO;

    private VisualFXBuilder(SimpleParticleType type) { this.type = type; }

    public static VisualFXBuilder create(SimpleParticleType type) { return new VisualFXBuilder(type); }

    public VisualFXBuilder at(double x, double y, double z) { this.origin = new Vec3(x, y, z); return this; }
    public VisualFXBuilder initialVelocity(double x, double y, double z) { this.speed = new Vec3(x, y, z); return this; }
    public VisualFXBuilder duration(int ticks) { this.data.maxAge = ticks; return this; }
    public VisualFXBuilder physics(boolean toggle) { this.data.hasPhysics = toggle; return this; }

    public VisualFXBuilder scale(float start, float end) {
        this.data.scaleStart = start; this.data.scaleEnd = end; return this;
    }

    public VisualFXBuilder alpha(float start, float end) {
        this.data.alphaStart = start; this.data.alphaEnd = end; return this;
    }

    public VisualFXBuilder color(Vector3f start, Vector3f end) {
        this.data.colorStart = start; this.data.colorEnd = end; return this;
    }

    public VisualFXBuilder behavior(IParticleMotion behavior) {
        this.data.motionLogic = behavior; return this;
    }

    public VisualFXBuilder texture(int id) {
        this.data.textureIndex = id; return this;
    }

    public void send() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            ParticleEngine.Factory.LINKER.set(this.data);
            mc.level.addParticle(type, origin.x, origin.y, origin.z, speed.x, speed.y, speed.z);
            ParticleEngine.Factory.LINKER.remove();
        }
    }
}