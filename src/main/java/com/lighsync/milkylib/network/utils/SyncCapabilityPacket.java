package com.lighsync.milkylib.network.utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCapabilityPacket {
    public final CompoundTag tag;

    public SyncCapabilityPacket(FriendlyByteBuf byteBuf) {
        this.tag = byteBuf.readNbt();
    }

    public SyncCapabilityPacket(CompoundTag tag) {
        this.tag = tag;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeNbt(this.tag);
    }

    public boolean handle(Supplier<NetworkEvent.Context> ctx) {
        return true;
    }
}