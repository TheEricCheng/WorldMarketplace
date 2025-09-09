package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class PackagerBlockEntity extends BlockEntity {
    public PackagerBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(ModRegistry.PACKAGER_BLOCK_ENTITY.get(), p_155229_, p_155230_);
    }
}
