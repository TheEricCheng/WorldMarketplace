package com.awwwsl.worldmarketplace;

import lombok.val;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Objects;

@Mod.EventBusSubscriber(modid = WorldmarketplaceMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ChunkGenerateListener {
    @SubscribeEvent
    public static void onChunkPopulate(final ChunkEvent.Load event) {
        if(!event.getLevel().isClientSide()) {
            if(event.isNewChunk()) {
                val level = (ServerLevel) event.getLevel();
                val registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
                for (val template : ModConfig.MarketConfig.marketTemplate) {
                    val structure = registry.get(ResourceLocation.parse(template.getVillageName()));
                    if (structure == null) {
                        WorldmarketplaceMod.LOGGER.warn("Structure not found: {}", template.getVillageName());
                        continue;
                    }
                    WorldmarketplaceMod.LOGGER.debug("Attempting to detect structure {} at {}", template.getVillageName(), event.getChunk().getPos());
                    val start = event.getChunk().getStartForStructure(structure);
                    if(start == null || start.equals(StructureStart.INVALID_START)) {
                        continue;
                    }
                    WorldmarketplaceMod.LOGGER.debug("Detected structure {} at {}", template.getVillageName(), event.getChunk().getPos());
                    val market = template.createMarket(ModConfig.NamePoolConfig.getNamePool());
                    ModSavedData.get(level).getMarkets().putIfAbsent(start.getChunkPos(), market);
                    ModSavedData.get(level).setDirty();
                }
            }
        }
    }
}
