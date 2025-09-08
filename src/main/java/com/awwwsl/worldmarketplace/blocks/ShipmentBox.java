package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ShipmentBox extends HorizontalDirectionalBlock implements EntityBlock {
    public ShipmentBox() {
        super(BlockBehaviour.Properties.of()
                .strength(-1.0F, 3_600_000.0F)
                .noLootTable()
                .mapColor(MapColor.WOOD)
                .sound(SoundType.WOOD)
        );
    }

    public static Item.Properties getItemProperties() {
        return new Item.Properties();
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return new ShipmentBoxBlockEntity(blockPos, blockState);
    }
}
