package com.lighsync.milkylib.capability;

import com.lighsync.milkylib.network.Networking;
import com.lighsync.milkylib.network.utils.SyncCapabilityPacket;
import com.lighsync.milkylib.registries.CapabilityRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class SyncCapabilityManager {
    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        sync(event.getEntity());
    }
    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        sync(event.getEntity());
    }
    @SubscribeEvent
    public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        sync(event.getEntity());
    }

    public static boolean sync(Player player) {
        if (player.level().isClientSide) return false;

        if (player instanceof ServerPlayer sp) {
            Networking.sendToClient(sp, new SyncCapabilityPacket(
                    CapabilityRegistry.getCap(player).serializeNBT()
            ));
            return true;
        }
        return false;
    }
}