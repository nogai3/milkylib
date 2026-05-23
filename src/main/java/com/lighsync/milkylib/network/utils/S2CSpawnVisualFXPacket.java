package com.lighsync.milkylib.network.utils;

import com.lighsync.milkylib.registries.ParticleRegistry;
import com.lighsync.milkylib.wellard.particle.builder.VisualFXBuilder;
import com.lighsync.milkylib.wellard.particle.math.MotionTemplates;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;
import org.joml.Vector3f;

import java.util.function.Supplier;

public class S2CSpawnVisualFXPacket {
    private final double x, y, z;
    private final int duration;
    private final float scaleStart, scaleEnd;
    private final float alphaStart, alphaEnd;
    private final Vector3f colorStart, colorEnd;

    private final int motionId;
    private final Vec3 motionVec;
    private final float motionParam1;
    private final int textureId;

    public S2CSpawnVisualFXPacket(double x, double y, double z, int duration,
                                  float scaleStart, float scaleEnd,
                                  float alphaStart, float alphaEnd,
                                  Vector3f colorStart, Vector3f colorEnd,
                                  int motionId, Vec3 motionVec, float motionParam1, int textureId) {
        this.x = x; this.y = y; this.z = z;
        this.duration = duration;
        this.scaleStart = scaleStart; this.scaleEnd = scaleEnd;
        this.alphaStart = alphaStart; this.alphaEnd = alphaEnd;
        this.colorStart = colorStart; this.colorEnd = colorEnd;
        this.motionId = motionId;
        this.motionVec = motionVec;
        this.motionParam1 = motionParam1;
        this.textureId = textureId;
    }

    public S2CSpawnVisualFXPacket(FriendlyByteBuf buf) {
        this.x = buf.readDouble(); this.y = buf.readDouble(); this.z = buf.readDouble();
        this.duration = buf.readInt();
        this.scaleStart = buf.readFloat(); this.scaleEnd = buf.readFloat();
        this.alphaStart = buf.readFloat(); this.alphaEnd = buf.readFloat();
        this.colorStart = buf.readVector3f(); this.colorEnd = buf.readVector3f();
        this.motionId = buf.readInt();
        this.motionVec = new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble());
        this.motionParam1 = buf.readFloat();
        this.textureId = buf.readInt();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeDouble(x); buf.writeDouble(y); buf.writeDouble(z);
        buf.writeInt(duration);
        buf.writeFloat(scaleStart); buf.writeFloat(scaleEnd);
        buf.writeFloat(alphaStart); buf.writeFloat(alphaEnd);
        buf.writeVector3f(colorStart); buf.writeVector3f(colorEnd);
        buf.writeInt(motionId);
        buf.writeDouble(motionVec.x); buf.writeDouble(motionVec.y); buf.writeDouble(motionVec.z);
        buf.writeFloat(motionParam1);
        buf.writeInt(textureId);
    }

    public static void handle(S2CSpawnVisualFXPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            if (Minecraft.getInstance().level != null) {
                VisualFXBuilder.create(ParticleRegistry.LIB_FX.get())
                        .at(packet.x, packet.y, packet.z)
                        .duration(packet.duration)
                        .scale(packet.scaleStart, packet.scaleEnd)
                        .alpha(packet.alphaStart, packet.alphaEnd)
                        .color(packet.colorStart, packet.colorEnd)
                        .behavior(MotionTemplates.getById(packet.motionId, packet.motionVec, packet.motionParam1, 0))
                        .texture(packet.textureId)
                        .send();
            }
        });
        context.setPacketHandled(true);
    }
}