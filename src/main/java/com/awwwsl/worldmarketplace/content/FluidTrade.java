package com.awwwsl.worldmarketplace.content;

import lombok.Getter;
import lombok.ToString;
import net.minecraft.nbt.CompoundTag;

@ToString
public final class FluidTrade implements ITrade, ICompoundTagSerializable<FluidTrade> {

    @Getter
    private boolean isSellTrade;

    @Override
    public FluidTrade read(CompoundTag compoundTag) {
        return null;
    }

    @Override
    public CompoundTag write(CompoundTag compoundTag) {
        return null;
    }
}
