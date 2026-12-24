package com.tomea.client;

import com.tomea.block.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.util.ARGB;

import java.util.List;

public class TomeaHatesBasketballClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockColorRegistry.register(
				List.of(BlockTintSources.constant(ARGB.opaque(0xF2F2F2))),
				ModBlocks.BASKETBALL_NET
		);
	}
}
