package com.lighsync.milkylib.utils;

import net.minecraft.nbt.Tag;

public interface NBTSerializable<T extends Tag> {
    T serializeNBT();
    void deserializeNBT(T value);
}