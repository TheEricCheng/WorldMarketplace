package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.NamePool;
import lombok.Getter;
import lombok.val;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = WorldmarketplaceMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModConfig {
    public static BigDecimal getStartBalanceValue() {
        return ForgeConfig.getStartBalanceValue();
    }
    public static void register() {
        ForgeConfig.register();
    }

    @SubscribeEvent
    public static void onLoad(final ModConfigEvent event) {
        if(event.getConfig().getModId().equals(WorldmarketplaceMod.MODID)) {
            ForgeConfig.onLoad(event);
            NamePoolConfig.onLoad(event);
        }
    }

    public static class ForgeConfig {
        private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
        private static final ForgeConfigSpec.ConfigValue<? extends String> START_BALANCE = BUILDER
                .comment("Starting balance for new players")
                .define("start_balance", "1000", it -> it instanceof String);

        @Getter
        private static BigDecimal startBalanceValue;
        public static final ForgeConfigSpec SPEC = BUILDER.build();

        public static void onLoad(final ModConfigEvent event) {
            startBalanceValue = new BigDecimal(START_BALANCE.get());
        }

        @SuppressWarnings("removal")
        public static void register() {
            val context = ModLoadingContext.get();
            context.registerConfig(net.minecraftforge.fml.config.ModConfig.Type.COMMON, ModConfig.ForgeConfig.SPEC, "worldmarketplace/config.toml");
        }
    }

    public static class NamePoolConfig {

        @Getter
        private static NamePool namePool;

        public static final File CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("worldmarketplace").resolve("name_pool.json").toFile();
        public static void onLoad(final ModConfigEvent event) {
            try {
                namePool = NamePool.load(CONFIG_FILE);
            } catch (IOException e) {
                if(e instanceof FileNotFoundException) {
                    WorldmarketplaceMod.LOGGER.warn("No name pool file found, using default");
                    try {
                        NamePool.write(NamePool.defaultPool(), CONFIG_FILE);
                    } catch (IOException ex) {
                        WorldmarketplaceMod.LOGGER.error("Error creating default name pool file", ex);
                    }
                } else {
                    WorldmarketplaceMod.LOGGER.error("Error loading name pool file, falling back to default one", e);
                }
                namePool = NamePool.defaultPool();
            }
        }
    }



    public static class MarketConfig {

    }
}
