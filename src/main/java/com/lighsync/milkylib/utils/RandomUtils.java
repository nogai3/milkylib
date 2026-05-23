package com.lighsync.milkylib.utils;

import net.minecraft.util.RandomSource;

import java.util.List;

public class RandomUtils {
    private static final RandomSource SHARED_RANDOM = RandomSource.create();

    public static float nextFloat(RandomSource random, float min, float max) {
        if (min >= max) return min;
        return min + random.nextFloat() * (max - min);
    }

    public static float nextFloat(float min, float max) {
        return nextFloat(SHARED_RANDOM, min, max);
    }

    public static int nextInt(RandomSource random, int min, int max) {
        if (min >= max) return min;
        return min + random.nextInt() * (max - min);
    }

    public static int nextInt(int min, int max) {
        return nextInt(SHARED_RANDOM, min, max);
    }

    public static boolean rollChance(RandomSource random, double chance) {
        return random.nextDouble() <= chance;
    }

    public static <T> T getRandomElement(RandomSource random, List<T> list) {
        if (list == null || list.isEmpty()) return null;
        return list.get(random.nextInt(list.size()));
    }
}