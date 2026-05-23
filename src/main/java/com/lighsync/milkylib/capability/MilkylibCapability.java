package com.lighsync.milkylib.capability;

import com.lighsync.milkylib.utils.NBTSerializable;
import com.lighsync.milkylib.utils.NBTUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class MilkylibCapability implements NBTSerializable<CompoundTag> {
    @Override
    public CompoundTag serializeNBT() {
        return serializeNBT(null);
    }

    public CompoundTag serializeNBT(@Nullable Level level) {
        CompoundTag tag = NBTUtils.serialize(this);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag value) {
        deserializeNBT(value, null);
    }

    public void deserializeNBT(CompoundTag tag, Level level) {
        NBTUtils.deserialize(this, tag);
    }
}