package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.MarketInstance;
import lombok.val;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ModSavedData extends SavedData {
    private ModSavedData() {}
    private final HashMap<ChunkPos, MarketInstance> markets = new HashMap<>();
    public Map<ChunkPos, MarketInstance> getMarkets() {
        return Collections.unmodifiableMap(markets);
    }
    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        for(val key : markets.keySet()) {
            compoundTag.put(Long.toString(key.toLong()), markets.get(key).save(new CompoundTag()));
        }
        return compoundTag;
    }
    public static ModSavedData load(CompoundTag nbt) {
        val data = new ModSavedData();
        for (val key : nbt.getAllKeys()) {
            data.markets.put(new ChunkPos(Long.parseLong(key)), MarketInstance.load(nbt.getCompound(key)));
        }
        return data;
    }

    public static ModSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                ModSavedData::load,
                ModSavedData::new,
                "worldmarketplace_data"
        );
    }
}
