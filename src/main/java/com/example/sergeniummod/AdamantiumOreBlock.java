package com.example.sergeniummod;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

public class AdamantiumOreBlock extends Block {
    public AdamantiumOreBlock() {
        super(Properties.of()
                .mapColor(MapColor.STONE)
                .requiresCorrectToolForDrops()
                .strength(3.0F, 3.0F)
        );
    }
}