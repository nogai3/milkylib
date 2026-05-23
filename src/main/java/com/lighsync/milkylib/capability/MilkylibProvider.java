package com.lighsync.milkylib.capability;

import com.lighsync.milkylib.registries.CapabilityRegistry;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;

public class MilkylibProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    private final MilkylibCapability cap = new MilkylibCapability();
    private final LazyOptional<MilkylibCapability> optional = LazyOptional.of(() -> cap);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == CapabilityRegistry.MILKYLIB_CAPABILITY ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        return cap.serializeNBT();
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        cap.deserializeNBT(nbt);
    }
}
