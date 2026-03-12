package com.example.sergeniummod;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class ArmorUtils {
    public static boolean hasFullAdamantiumSet(Player player) {
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);

        return head.getItem() == ModItems.ADAMANTIUM_HELMET.get() &&
                chest.getItem() == ModItems.ADAMANTIUM_CHESTPLATE.get() &&
                legs.getItem() == ModItems.ADAMANTIUM_LEGGINGS.get() &&
                feet.getItem() == ModItems.ADAMANTIUM_BOOTS.get();
    }
}