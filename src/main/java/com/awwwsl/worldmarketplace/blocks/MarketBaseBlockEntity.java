package com.awwwsl.worldmarketplace.blocks;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/// use MarketBaseBlockEntityImpl instead
@Deprecated(forRemoval = true)
public abstract class MarketBaseBlockEntity extends BlockEntity {
    @Getter
    @Setter
    @Nullable
    private ChunkPos marketPos;
    public MarketBaseBlockEntity(BlockEntityType<?> p_155228_, BlockPos p_155229_, BlockState p_155230_) {
        super(p_155228_, p_155229_, p_155230_);
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (marketPos != null) {
            compoundTag.putLong("marketPos", marketPos.toLong());
        }
    }

    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("marketPos")) {
            marketPos = new ChunkPos(compoundTag.getLong("marketPos"));
        }
    }
}
