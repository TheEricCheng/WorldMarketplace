package com.awwwsl.worldmarketplace.content;

import lombok.val;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.stream.Collectors;

public record MarketInstance(
        Map<String, MarketItemInstance> items,
        String name
) {
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        for (val key : items.keySet()) {
            compoundTag.put(key, items.get(key).save(new CompoundTag()));
        }
        compoundTag.putString("name", name);
        return compoundTag;
    }

    public static MarketInstance load(@NotNull CompoundTag compoundTag) {
        val items = compoundTag.getAllKeys().stream().collect(
                Collectors.toMap(
                        key -> key,
                        key -> MarketItemInstance.load(compoundTag.getCompound(key))
                )
        );
        val name = compoundTag.getString("name");
        return new MarketInstance(items, name);
    }
}
