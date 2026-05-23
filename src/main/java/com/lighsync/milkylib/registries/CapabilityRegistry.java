package com.lighsync.milkylib.registries;

import com.lighsync.milkylib.capability.MilkylibCapability;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CapabilityRegistry {
    public static final Capability<MilkylibCapability> MILKYLIB_CAPABILITY = CapabilityManager.get(new CapabilityToken<MilkylibCapability>() {
    });

    public static LazyOptional<MilkylibCapability> getMilkylibCapability(Player player) {
        return player.getCapability(MILKYLIB_CAPABILITY);
    }

    public static MilkylibCapability getCap(Player player) {
        return getMilkylibCapability(player).orElseThrow(() ->
                new IllegalStateException("Capability not present!")
        );
    }

    @SubscribeEvent
    public static void onCapabilityRegistry(RegisterCapabilitiesEvent event) {
        event.register(MilkylibCapability.class);
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();
        oldPlayer.reviveCaps();
        oldPlayer.getCapability(MILKYLIB_CAPABILITY).ifPresent(oldData -> {
            newPlayer.getCapability(MILKYLIB_CAPABILITY).ifPresent(newData -> {
                newData.deserializeNBT(oldData.serializeNBT());
            });
        });
        oldPlayer.invalidateCaps();
    }
}