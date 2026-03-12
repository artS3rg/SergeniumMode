package com.example.sergeniummod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

@Mod(SergeniumMod.MOD_ID)
public class SergeniumMod {
    public static final String MOD_ID = "sergeniummod";

    // Регистрация креативных вкладок
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public SergeniumMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();


        // Регистрируем предметы
        ModItems.ITEMS.register(modEventBus);
        // Регистрируем блоки
        ModItems.BLOCKS.register(modEventBus);
        // Регистрируем креативные вкладки
        CREATIVE_MODE_TABS.register(modEventBus);
        registerCreativeTabs();
    }

    private void registerCreativeTabs() {
        CREATIVE_MODE_TABS.register("sergenium_tab", () -> CreativeModeTab.builder()
                .icon(() -> new ItemStack(ModItems.ADAMANTIUM_INGOT.get()))
                .title(Component.translatable("itemGroup.sergeniummod"))
                .displayItems((parameters, output) -> {
                    output.accept(ModItems.ADAMANTIUM_ORE_BLOCK_ITEM.get());
                    output.accept(ModItems.ADAMANTIUM_ORE.get());
                    output.accept(ModItems.RAW_ADAMANTIUM_BLOCK_ITEM.get());
                    output.accept(ModItems.ADAMANTIUM_INGOT.get());
                    output.accept(ModItems.ADAMANTIUM_BLOCK_ITEM.get());
                    output.accept(ModItems.ADAMANTIUM_SWORD.get());
                    output.accept(ModItems.ADAMANTIUM_PICKAXE.get());
                    output.accept(ModItems.ADAMANTIUM_AXE.get());
                    output.accept(ModItems.ADAMANTIUM_HOE.get());
                    output.accept(ModItems.ADAMANTIUM_SHOVEL.get());
                    output.accept(ModItems.ADAMANTIUM_HELMET.get());
                    output.accept(ModItems.ADAMANTIUM_CHESTPLATE.get());
                    output.accept(ModItems.ADAMANTIUM_LEGGINGS.get());
                    output.accept(ModItems.ADAMANTIUM_BOOTS.get());
                })
                .build());
    }
}