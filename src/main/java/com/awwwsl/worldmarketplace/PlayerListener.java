package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.api.PlayerVillageRepo;
import com.awwwsl.worldmarketplace.api.WorldMarketDefaults;
import com.awwwsl.worldmarketplace.blocks.MarketBlockEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraftforge.event.level.ChunkWatchEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.network.PacketDistributor;

public class PlayerListener {
    @SubscribeEvent
    public void onPlayerWatchChunk(ChunkWatchEvent.Watch event) {
        WorldmarketplaceMod.LOGGER.debug("onPlayerWatchChunk: triggered");
        var player = event.getPlayer();
        ServerLevel level = player.serverLevel();
        WorldMarketDefaults defaults;
        try { // config not exists issue
            defaults = ModConfig.getWorldMarket(event.getLevel().getServer());
            ModConfig.getNamePool(event.getLevel().getServer()); // ensure name pool is loaded
        }
        catch(Exception ex) {
            WorldmarketplaceMod.LOGGER.error("Failed to load world market defaults", ex);
            return;
        }
        var center = WorldmarketplaceMod.Utils.queryCenter(level, player.getOnPos(), defaults);
        if(center != StructureStart.INVALID_START){
            MarketSavedData data = MarketSavedData.get(level);
            var market = data.getMarket(level, center.getChunkPos());
            if (market == null) {
                MarketBlockEntity.initializeMarket(
                    level,
                    center
                );
            }
            market = data.getMarket(level, center.getChunkPos());
            if (market == null) {
                WorldmarketplaceMod.LOGGER.error("Failed to generate market at {}", center.getChunkPos());
                return;
            }
            if(!PlayerVillageRepo.hasPlayerVisitedVillage(player, center.getChunkPos())) {
                PlayerVillageRepo.setPlayerHasVisitedVillage(player, center.getChunkPos(), true);
                var packet = new LocalizedName.Packet(market.name());
                ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
            }
        }
    }
}
