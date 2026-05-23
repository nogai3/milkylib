package com.lighsync.milkylib.wellard.particle.engine;

import com.lighsync.milkylib.wellard.particle.data.CustomParticleData;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class ParticleEngine extends TextureSheetParticle {
    private final CustomParticleData data;
    private final Vec3 baseMotion;

    public ParticleEngine(ClientLevel level, double x, double y, double z, double mx, double my, double mz, SpriteSet sprites, CustomParticleData data) {
        super(level, x, y, z, mx, my, mz);
        this.data = data;
        this.baseMotion = new Vec3(mx, my, mz);

        this.lifetime = data.maxAge;
        this.hasPhysics = data.hasPhysics;

        this.quadSize = data.scaleStart;
        this.alpha = data.alphaStart;

        Vector3f startColor = data.colorStart;
        this.rCol = startColor.x();
        this.gCol = startColor.y();
        this.bCol = startColor.z();

        // this.pickSprite(sprites);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }

        float ratio = (float) this.age / (float) this.lifetime;
        Vec3 currentPos = new Vec3(this.x, this.y, this.z);
        Vec3 newVelocity = data.motionLogic.getVelocity(currentPos, baseMotion, ratio);

        this.xd = newVelocity.x;
        this.yd = newVelocity.y;
        this.zd = newVelocity.z;

        this.move(this.xd, this.yd, this.zd);
        this.xd *= 0.98D; this.yd *= 0.98D; this.zd *= 0.98D;

        this.alpha = data.getAlpha(ratio);
        this.quadSize = data.getScale(ratio);

        Vector3f currentColor = data.getColor(ratio);
        this.rCol = currentColor.x();
        this.gCol = currentColor.y();
        this.bCol = currentColor.z();
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;
        public static final ThreadLocal<CustomParticleData> LINKER = ThreadLocal.withInitial(CustomParticleData::new);

        public Factory(SpriteSet sprites) { this.sprites = sprites; }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel lvl, double x, double y, double z, double mx, double my, double mz) {
            CustomParticleData currentData = LINKER.get();
            ParticleEngine particle = new ParticleEngine(lvl, x, y, z, mx, my, mz, this.sprites, currentData);
            particle.setSprite(this.sprites.get(currentData.textureIndex, currentData.maxAge));
            return particle;
        }
    }
}