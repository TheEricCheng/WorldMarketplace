package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class ShipmentBoxBlockEntity extends MarketBaseBlockEntity {
    public ShipmentBoxBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModRegistry.SHIPMENT_BOX_BLOCK_ENTITY.get(), blockPos, blockState);
    }
}
