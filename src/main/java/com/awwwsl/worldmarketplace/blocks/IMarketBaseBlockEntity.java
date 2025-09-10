package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.world.level.ChunkPos;
import org.jetbrains.annotations.Nullable;

public interface IMarketBaseBlockEntity {
    @Nullable
    ChunkPos getMarketPos();
    void setMarketPos(@Nullable ChunkPos pos);
}
