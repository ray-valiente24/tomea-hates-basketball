package com.tomea;

import com.tomea.block.ModBlocks;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final CreativeModeTab TOMEA_HATES_BASKETBALL_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            TomeaHatesBasketball.id("tomeahatesbasketball_tab"),
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tomeahatesbasketball.tomeahatesbasketball_tab"))
                    .icon(() -> new ItemStack(ModBlocks.BASKETBALL))
                    .displayItems((context, entries) -> {

                        // Blocks
                        entries.accept(ModBlocks.BASKETBALL);
                        entries.accept(ModBlocks.BASKETBALL_NET);
                    })
                    .build()
    );

    public static void initialize() {
        TomeaHatesBasketball.LOGGER.info("Registering Creative Tabs for " + TomeaHatesBasketball.MOD_ID);
    }

}