package com.example.sergeniummod;

import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SergeniumMod.MOD_ID);

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SergeniumMod.MOD_ID);

    // Блок руды
    public static final RegistryObject<Block> ADAMANTIUM_ORE_BLOCK = BLOCKS.register("adamantium_ore",
            AdamantiumOreBlock::new);

    // Предмет блока руды
    public static final RegistryObject<Item> ADAMANTIUM_ORE_BLOCK_ITEM = ITEMS.register("adamantium_ore",
            () -> new BlockItem(ADAMANTIUM_ORE_BLOCK.get(), new Item.Properties()));

    // Блок руды
    public static final RegistryObject<Block> ADAMANTIUM_BLOCK = BLOCKS.register("adamantium_block",
            AdamantiumOreBlock::new);

    // Предмет блока руды
    public static final RegistryObject<Item> ADAMANTIUM_BLOCK_ITEM = ITEMS.register("adamantium_block",
            () -> new BlockItem(ADAMANTIUM_BLOCK.get(), new Item.Properties()));

    // Блок руды
    public static final RegistryObject<Block> RAW_ADAMANTIUM_BLOCK = BLOCKS.register("raw_adamantium_block",
            AdamantiumOreBlock::new);

    // Предмет блока руды
    public static final RegistryObject<Item> RAW_ADAMANTIUM_BLOCK_ITEM = ITEMS.register("raw_adamantium_block",
            () -> new BlockItem(RAW_ADAMANTIUM_BLOCK.get(), new Item.Properties()));

    // Ore
    public static final RegistryObject<Item> ADAMANTIUM_ORE =
            ITEMS.register("raw_adamantium", () ->
                    new Item(new Item.Properties()));

    // Ingot
    public static final RegistryObject<Item> ADAMANTIUM_INGOT =
            ITEMS.register("adamantium_ingot", () ->
                    new Item(new Item.Properties()));

    // Pickaxe
    public static final RegistryObject<Item> ADAMANTIUM_PICKAXE =
            ITEMS.register("adamantium_pickaxe", () ->
                    new AdamantiumPickaxeItem(
                            Tiers.NETHERITE,
                            new Item.Properties().durability(2048)
                    ));

    // Sword
    public static final RegistryObject<Item> ADAMANTIUM_SWORD =
            ITEMS.register("adamantium_sword", () ->
                    new SwordItem(
                            Tiers.NETHERITE,
                            new Item.Properties().durability(2048)
                    ));

    // Shovel
    public static final RegistryObject<Item> ADAMANTIUM_SHOVEL =
            ITEMS.register("adamantium_shovel", () ->
                    new ShovelItem(
                            Tiers.NETHERITE,
                            new Item.Properties().durability(2048)
                    ));

    // Axe
    public static final RegistryObject<Item> ADAMANTIUM_AXE =
            ITEMS.register("adamantium_axe", () ->
                    new AxeItem(
                            Tiers.NETHERITE,
                            new Item.Properties().durability(2048)
                    ));

    // Hoe
    public static final RegistryObject<Item> ADAMANTIUM_HOE =
            ITEMS.register("adamantium_hoe", () ->
                    new HoeItem(
                            Tiers.NETHERITE,
                            new Item.Properties().durability(2048)
                    ));

    // Helmet
    public static final RegistryObject<Item> ADAMANTIUM_HELMET =
            ITEMS.register("adamantium_helmet", () ->
                    new ArmorItem(
                            ArmorMaterials.NETHERITE,
                            ArmorItem.Type.HELMET,
                            new Item.Properties().durability(2048)
                    ));

    // Chestplate
    public static final RegistryObject<Item> ADAMANTIUM_CHESTPLATE =
            ITEMS.register("adamantium_chestplate", () ->
                    new ArmorItem(
                            ArmorMaterials.NETHERITE,
                            ArmorItem.Type.CHESTPLATE,
                            new Item.Properties().durability(2048)
                    ));

    // Leggings
    public static final RegistryObject<Item> ADAMANTIUM_LEGGINGS =
            ITEMS.register("adamantium_leggings", () ->
                    new ArmorItem(
                            ArmorMaterials.NETHERITE,
                            ArmorItem.Type.LEGGINGS,
                            new Item.Properties().durability(2048)
                    ));

    // Boots
    public static final RegistryObject<Item> ADAMANTIUM_BOOTS =
            ITEMS.register("adamantium_boots", () ->
                    new ArmorItem(
                            ArmorMaterials.NETHERITE,
                            ArmorItem.Type.BOOTS,
                            new Item.Properties().durability(2048)
                    ));
}