package com.awwwsl.worldmarketplace.content;

import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

public record MarketItemInstance(
        int level,
        BigDecimal basePrice,
        long stock,
        long maxStock
) {
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        compoundTag.putInt("level", level);
        compoundTag.putString("basePrice", basePrice.toString());
        compoundTag.putLong("stock", stock);
        compoundTag.putLong("maxStock", maxStock);
        return compoundTag;
    }

    public static MarketItemInstance load(@NotNull CompoundTag compoundTag) {
        int level = compoundTag.getInt("level");
        BigDecimal basePrice = new BigDecimal(compoundTag.getString("basePrice"));
        long stock = compoundTag.getLong("stock");
        long maxStock = compoundTag.getLong("maxStock");
        return new MarketItemInstance(level, basePrice, stock, maxStock);
    }
}
