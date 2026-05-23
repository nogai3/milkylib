package com.lighsync.milkylib.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;
import java.util.function.Predicate;

public class WorldUtils {
    @SuppressWarnings("unchecked")
    public static <T extends Entity>List<T> getEntitiesInRadius(Level level, Class<? extends T> entityClass, BlockPos pos, double radius) {
        AABB area = new AABB(pos).inflate(radius);
        return (List<T>) level.getEntitiesOfClass(entityClass, area, Entity::isAlive);
    }

    @SuppressWarnings("unchecked")
    public static <T extends Entity>List<T> getEntitiesInRadius(Level level, Class<? extends T> entityClass, BlockPos pos, double radius, Predicate<T> filter) {
        AABB area = new AABB(pos).inflate(radius);
        return (List<T>) level.getEntitiesOfClass(entityClass, area, entity -> entity.isAlive() && filter.test((T) entity));
    }

    public static void spawnLighting(Level level, BlockPos pos, boolean effectOnly) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(serverLevel);
            if (lightning != null) {
                lightning.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
                lightning.setVisualOnly(effectOnly);
                serverLevel.addFreshEntity(lightning);
            }
        }
    }

    public static boolean isBlockLoaded(Level level, BlockPos pos) {
        return level.hasChunk(pos.getX(), pos.getZ());
    }
}