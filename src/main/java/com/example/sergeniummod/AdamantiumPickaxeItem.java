package com.example.sergeniummod;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class AdamantiumPickaxeItem extends PickaxeItem {

    public AdamantiumPickaxeItem(Tier tier, Properties props) {
        super(tier, props);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
        if (!level.isClientSide && entity instanceof Player player && !player.isCrouching()) {
            break3x3x1(level, pos, player, stack);
        }
        return super.mineBlock(stack, level, state, pos, entity);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc3"));
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc4"));
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc5"));
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc6"));
        } else {
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc"));
            tooltip.add(Component.translatable("item.sergeniummod.adamantium_pickaxe.desc2"));
        }
    }

    private void break3x3x1(Level level, BlockPos center, Player player, ItemStack tool) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        // направление взгляда игрока
        Vec3 look = player.getLookAngle();

        // Определяем основную ось направления (X/Y/Z)
        double ax = Math.abs(look.x);
        double ay = Math.abs(look.y);
        double az = Math.abs(look.z);

        // Перебираем область 3x3 вокруг центра
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                BlockPos target = null;

                if (ax > ay && ax > az) {
                    // игрок смотрит по X → плоскость YZ
                    target = center.offset(0, dy, dx);
                } else if (ay > ax && ay > az) {
                    // игрок смотрит по Y → плоскость XZ
                    target = center.offset(dx, 0, dy);
                } else {
                    // игрок смотрит по Z → плоскость XY
                    target = center.offset(dx, dy, 0);
                }

                // не ломаем центральный блок повторно
                if (target != null && !target.equals(center)) {
                    BlockState state = serverLevel.getBlockState(target);
                    if (state.getDestroySpeed(serverLevel, target) >= 0) {
                        serverLevel.destroyBlock(target, true, player);
                        tool.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    }
                }
            }
        }
    }
}