package com.lighsync.milkylib;

import com.lighsync.milkylib.network.Networking;
import com.lighsync.milkylib.registries.ParticleRegistry;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Milkylib.MODID)
public class Milkylib {
    public static final String MODID = "milkylib";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Milkylib() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);

        ParticleRegistry.PARTICLES.register(modEventBus);

        Networking.init();
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    public static Logger getLogger() { return LOGGER; }
}