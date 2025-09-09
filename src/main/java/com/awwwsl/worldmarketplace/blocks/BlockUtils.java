package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class BlockUtils {
    public static boolean statePredicateNever(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }
}
