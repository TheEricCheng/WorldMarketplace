package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class BlockUtils {
    public static final IntegerProperty MULTI_BLOCK_PART = IntegerProperty.create("multi_block_part", 0, 255);
    public static boolean statePredicateNever(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    public interface ImplExclude {
        CompoundTag saveAdditional(CompoundTag tag);
        CompoundTag load(CompoundTag tag);
    }
}
