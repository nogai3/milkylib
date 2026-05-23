package com.lighsync.milkylib.items;

import com.lighsync.milkylib.utils.ColorUtils;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.util.List;

public class TootipableBlockItem extends BlockItem {
    private final int tc;
    private final Color startColor;
    private final Color endColor;

    public TootipableBlockItem(Block block, Item.Properties properties, int tc, Color startColor, Color endColor) {
        super(block, properties);
        this.tc = tc;
        this.startColor = startColor;
        this.endColor = endColor;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> components, TooltipFlag flag) {
        components.add(Component.empty());
        if (InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), InputConstants.KEY_LSHIFT)) {
            for (int i = 1; i <= tc; i++) {
                // components.add(Component.translatable(String.format("%s.tooltip.%s", stack.getDescriptionId(), i)).withStyle(ChatFormatting.GRAY));
                components.add(ColorUtils.createTranslatableGradientText(String.format("%s.tooltip.%s", stack.getDescriptionId(), i), startColor, endColor));
            }
        } else {
            // components.add(Component.translatable("milkylib.tooltip.press_shift").withStyle(ChatFormatting.GRAY));
            components.add(ColorUtils.createTranslatableGradientText("milkylib.tooltip.press_shift", startColor, endColor));
        }
        components.add(Component.empty());
        super.appendHoverText(stack, level, components, flag);
    }
}