package com.lighsync.milkylib.utils;

import com.mojang.blaze3d.Blaze3D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;

import java.awt.*;

public class ColorUtils {
    public static int toIntFormatFromRGBA(int r, int g, int b, int a) {
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
    public static int toIntFormatFromRGB(int r, int g, int b) { return toIntFormatFromRGBA(r, g, b, 1); }
    public static int toIntFormatFromHEX(String hex) {
        int i = getDecodedInteger(hex);
        int r = (i >> 16) & 0xFF, g = (i >> 8) & 0xFF, b = i & 0xFF;
        return toIntFormatFromRGB(r, g, b);
    }
    public static int toIntFormatFromString(String color) {
        color = color.toUpperCase();
        int r = 0, g = 0, b = 0;
        switch (color) {
            case "CYAN" -> { r = 0; g = 255; b = 255; }
            case "GREEN" -> { r = 0; g = 128; b = 0; }
            case "LIGHT_BLUE" -> { r = 173; g = 216; b = 230; }
            case "LIGHT_GRAY"-> { r = 192; g = 192; b = 192; }
            case "MAGENTA" -> { r = 255; g = 0; b = 255; }
            case "ORANGE" -> { r = 255; g = 165; b = 0; }
            case "PINK" -> { r = 255; g = 192; b = 203; }
            case "PURPLE" -> { r = 128; g = 0; b = 128; }
            case "RED" -> { r = 255; g = 0; b = 0; }
            case "WHITE" -> { r = 255; g = 255; b = 255; }
            case "YELLOW" -> { r = 255; g = 255; b = 0; }
            case "BLACK" -> { r = 0; g = 0; b = 0; }
            case "BROWN" -> { r = 165; g = 42; b = 42; }
            case "LIME" -> { r = 0; g = 255; b = 0; }
            case "BLUE" -> { r = 0; g = 0; b = 255; }
            case "GRAY" -> { r = 128; g = 128; b = 128; }
            default -> { r = 0; g = 0; b = 0; }
        }
        return toIntFormatFromRGB(r, g, b);
    }

    public static int getRFromInt(int color) { return (color >> 16) & 0xFF; }
    public static int getGFromInt(int color) { return (color >> 8) & 0xFF; }
    public static int getBFromInt(int color) { return color & 0xFF; }
    public static int getAFromInt(int color) { return (color >> 24) & 0xFF; }

    public static int getRFromHex(String hex) { return getRFromInt(getDecodedInteger(hex)); }
    public static int getGFromHex(String hex) { return getGFromInt(getDecodedInteger(hex)); }
    public static int getBFromHex(String hex) { return getBFromInt(getDecodedInteger(hex)); }
    public static int getAFromHex(String hex) { return getAFromInt(getDecodedInteger(hex)); }

    private static int getDecodedInteger(String hex) {
        Integer integer = Integer.decode(hex);
        return integer.intValue();
    }

    public static Component createGradientText(String text, Color startColor, Color endColor) {
        return createGradientText(text, startColor, endColor, 2.0F, 6.0F);
    }

    public static Component createTranslatableGradientText(String text, Color startColor, Color endColor) {
        return createTranslatableGradientText(text, startColor, endColor, 2.0F, 6.0F);
    }

    public static Component createGradientText(String text, Color startColor, Color endColor, float speedDivider, float waveWidth) {
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return Component.literal(text);
        }
        float tick = (float) (Blaze3D.getTime() * 20.0D);
        if (Minecraft.getInstance() != null) {
            tick += Minecraft.getInstance().getPartialTick();
        }

        int waveCenter = (int) (tick / speedDivider % (text.length() + 10)) - 5;
        MutableComponent mutableComponent = Component.empty();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            float distance = Math.abs(i - waveCenter);

            float t = Mth.clamp(1.0F - distance / waveWidth, 0.0F, 1.0F);

            int r = (int) Mth.lerp(t, endColor.getRed(), startColor.getRed());
            int g = (int) Mth.lerp(t, endColor.getGreen(), startColor.getGreen());
            int b = (int) Mth.lerp(t, endColor.getBlue(), startColor.getBlue());

            int colorRGB = toIntFormatFromRGB(r, g, b);

            mutableComponent.append(Component.literal(String.valueOf(c)).withStyle(Style.EMPTY.withColor(colorRGB)));
        }
        return mutableComponent;
    }
    public static Component createTranslatableGradientText(String translationKey, Color startColor, Color endColor, float speedDivider, float waveWidth) {
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return Component.translatable(translationKey);
        }
        String translatedText = I18n.get(translationKey);

        float tick = (float) (Blaze3D.getTime() * 20.0D);
        if (Minecraft.getInstance() != null) {
            tick += Minecraft.getInstance().getPartialTick();
        }

        int waveCenter = (int) (tick / speedDivider % (translatedText.length() + 10)) - 5;
        MutableComponent mutableComponent = Component.empty();

        for (int i = 0; i < translatedText.length(); i++) {
            char c = translatedText.charAt(i);
            float distance = Math.abs(i - waveCenter);

            float t = Mth.clamp(1.0F - distance / waveWidth, 0.0F, 1.0F);

            int r = (int) Mth.lerp(t, endColor.getRed(), startColor.getRed());
            int g = (int) Mth.lerp(t, endColor.getGreen(), startColor.getGreen());
            int b = (int) Mth.lerp(t, endColor.getBlue(), startColor.getBlue());

            int colorRGB = toIntFormatFromRGB(r, g, b);

            mutableComponent.append(Component.literal(String.valueOf(c)).withStyle(Style.EMPTY.withColor(colorRGB)));
        }

        return mutableComponent;
    }

    public static Component createGradientText(Component component, Color startColor, Color endColor) {
        return createGradientText(component, startColor, endColor, 2.0F, 6.0F);
    }

    public static Component createGradientText(Component component, Color startColor, Color endColor, float speedDivider, float waveWidth) {
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return component;
        }
        String plainText = component.getString();
        return createGradientText(plainText, startColor, endColor, speedDivider, waveWidth);
    }

    public static int[] getGradientFrameColors(Color startColor, Color endColor, float speed) {
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return new int[]{0xFFFFFFFF, 0xFFFFFFFF};
        }

        float tick = (float) (Blaze3D.getTime() * 20.0D);
        if (Minecraft.getInstance() != null) {
            tick += Minecraft.getInstance().getPartialTick();
        }

        float progressTop = (float) (0.5D * (1.0D + Math.sin((tick / speed) * Math.PI * 2.0D)));
        float progressBottom = (float) (0.5D * (1.0D + Math.sin((tick / speed) * Math.PI * 2.0D + Math.PI / 2.0D)));

        int r1 = (int) Mth.lerp(progressTop, endColor.getRed(), startColor.getRed());
        int g1 = (int) Mth.lerp(progressTop, endColor.getGreen(), startColor.getGreen());
        int b1 = (int) Mth.lerp(progressTop, endColor.getBlue(), startColor.getBlue());

        int r2 = (int) Mth.lerp(progressBottom, endColor.getRed(), startColor.getRed());
        int g2 = (int) Mth.lerp(progressBottom, endColor.getGreen(), startColor.getGreen());
        int b2 = (int) Mth.lerp(progressBottom, endColor.getBlue(), startColor.getBlue());

        int colorTop = (0xFF << 24) | (r1 << 16) | (g1 << 8) | b1;
        int colorBottom = (0xFF << 24) | (r2 << 16) | (g2 << 8) | b2;

        return new int[]{colorTop, colorBottom};
    }
}