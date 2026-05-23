package com.lighsync.milkylib.registries;

import com.lighsync.milkylib.Milkylib;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ParticleRegistry {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Milkylib.MODID);
    public static final RegistryObject<SimpleParticleType> LIB_FX = PARTICLES.register("lib_fx", () -> new SimpleParticleType(false));
}