package com.tomea.block;

import com.tomea.TomeaHatesBasketball;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block BASKETBALL = registerBlock(
            "basketball",
            properties -> new BasketballBlock(new ColorRGBA(0xEE6730), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).sound(SoundType.FROGLIGHT)
    );

    public static final Block BASKETBALL_NET = registerBlock(
            "basketball_net",
            properties -> new BasketballNetBlock(0.0f, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
    );

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, TomeaHatesBasketball.id(name));
        Block block = factory.apply(properties.setId(blockKey));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, TomeaHatesBasketball.id(name));
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    public static void initialize() {
        TomeaHatesBasketball.LOGGER.info("Registering Blocks for " + TomeaHatesBasketball.MOD_ID);
    }
}
