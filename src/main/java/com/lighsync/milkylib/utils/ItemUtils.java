package com.lighsync.milkylib.utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class ItemUtils {
    public static CompoundTag getOrCreateTag(ItemStack stack) {
        return stack.getOrCreateTag();
    }

    public static void setString(ItemStack stack, String key, String value) {
        getOrCreateTag(stack).putString(key, value);
    }

    public static String getString(ItemStack stack, String key) {
        if (!stack.hasTag()) return "";
        return stack.getTag().getString(key);
    }

    public static void setInt(ItemStack stack, String key, int value) {
        getOrCreateTag(stack).putInt(key, value);
    }

    public static int getInt(ItemStack stack, String key) {
        if (!stack.hasTag()) return 0;
        return stack.getTag().getInt(key);
    }

    public static void addEnchantment(ItemStack stack, Enchantment enchantment, int level) {
        CompoundTag tag = getOrCreateTag(stack);
        EnchantmentHelper.setEnchantments(EnchantmentHelper.getEnchantments(stack), stack);
        stack.enchant(enchantment, level);
    }

    public static boolean hasEnchantment(ItemStack stack, Enchantment enchantment) {
        return EnchantmentHelper.getTagEnchantmentLevel(enchantment, stack) > 0;
    }
}