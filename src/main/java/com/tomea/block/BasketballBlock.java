package com.tomea.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.state.BlockState;

public class BasketballBlock extends ColoredFallingBlock {

    // 3.7 m/s = 3.7 blocks/sec ÷ 20 ticks/sec = -0.185 blocks/tick
    private static final double BASKETBALL_FALL_SPEED = -0.185;

    public BasketballBlock(ColorRGBA dustColor, Properties properties) {
        super(dustColor, properties);
    }

    @Override
    public void onLand(Level level, BlockPos pos, BlockState state, BlockState replaceableState, FallingBlockEntity fallingBlock) {
        super.onLand(level, pos, state, replaceableState, fallingBlock);
        if (!level.isClientSide()) {
            // Plays a deep basketball thump when the falling block lands
            level.playSound(null, pos, SoundEvents.NOTE_BLOCK_BASEDRUM.value(), SoundSource.BLOCKS, 1.0F, 1.1F);
        }
    }
}