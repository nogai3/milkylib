package com.lighsync.milkylib;

import com.lighsync.milkylib.registries.ParticleRegistry;
import com.lighsync.milkylib.wellard.particle.engine.ParticleEngine;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Milkylib.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MilkylibClient {
    @SubscribeEvent
    public static void onParticleRegister(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ParticleRegistry.LIB_FX.get(), (sprites) -> {
            return new ParticleEngine.Factory(sprites);
        });
    }
}