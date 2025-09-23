package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.Market;
import lombok.Getter;
import lombok.val;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.UUID;

public class ModSavedData extends SavedData {
    private ModSavedData() {}
    @NotNull
    @Getter
    private final HashMap<UUID, BigDecimal> balances = new HashMap<>();
    @NotNull
    @Getter
    private final HashMap<ChunkPos, Market> markets = new HashMap<>();
    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        val rootMarkets = new CompoundTag();
        val rootBalances = new CompoundTag();
        for(val key : markets.keySet()) {
            rootMarkets.put(Long.toString(key.toLong()), markets.get(key).write());
        }
        for(val key : balances.keySet()) {
            rootBalances.putString(key.toString(), balances.get(key).toString());
        }
        compoundTag.put("markets", rootMarkets);
        compoundTag.put("balances", rootBalances);
        return compoundTag;
    }
    public static ModSavedData load(CompoundTag nbt) {
        val data = new ModSavedData();
        val rootMarkets = nbt.getCompound("markets");
        val rootBalances = nbt.getCompound("balances");
        for(val key : rootMarkets.getAllKeys()) {
            val chunkPos = new ChunkPos(Long.parseLong(key));
            val market = new Market().read(rootMarkets.getCompound(key));
            data.markets.put(chunkPos, market);
        }
        for(val key : rootBalances.getAllKeys()) {
            try {
                val uuid = UUID.fromString(key);
                val balance = new BigDecimal(rootBalances.getString(key));
                data.balances.put(uuid, balance);
            } catch(NumberFormatException e) {
                WorldmarketplaceMod.LOGGER.warn("Corrupted balance in saved data for uuid {}: {}", key, rootBalances.getString(key));
            } catch (IllegalArgumentException e) {
                WorldmarketplaceMod.LOGGER.warn("Corrupted uuid in saved data: {}", key);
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
