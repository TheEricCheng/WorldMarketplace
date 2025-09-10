package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.MarketInstance;
import lombok.Getter;
import lombok.val;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ModSavedData extends SavedData {
    private ModSavedData() {}
    @Getter
    private final HashMap<UUID, BigDecimal> balances = new HashMap<>();
    private final HashMap<ChunkPos, MarketInstance> markets = new HashMap<>();
    public Map<ChunkPos, MarketInstance> getMarkets() {
        return Collections.unmodifiableMap(markets);
    }
    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        for(val key : markets.keySet()) {
            compoundTag.put(Long.toString(key.toLong()), markets.get(key).save(new CompoundTag()));
        }
        for(val key : balances.keySet()) {
            compoundTag.putString(key.toString(), balances.get(key).toString());
        }
        return compoundTag;
    }
    public static ModSavedData load(CompoundTag nbt) {
        val data = new ModSavedData();
        for (val key : nbt.getAllKeys()) {
            data.markets.put(new ChunkPos(Long.parseLong(key)), MarketInstance.load(nbt.getCompound(key)));
        }
        for (val key : nbt.getAllKeys()) {
            try {
                val uuid = UUID.fromString(key);
                val balance = new BigDecimal(nbt.getString(key));
                data.balances.put(uuid, balance);
            } catch (IllegalArgumentException e) {
                // Not a UUID, skip
            }
        }
        return data;
    }

    public void reset() {
        balances.clear();
        markets.clear();
        setDirty();
    }

    public static ModSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                ModSavedData::load,
                ModSavedData::new,
                "worldmarketplace_data"
        );
    }
}
