package com.awwwsl.worldmarketplace;

import lombok.val;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.math.BigDecimal;
import java.util.HashMap;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = WorldmarketplaceMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    public static BigDecimal getStartBalanceValue() {
        return ForgeConfig.getStartBalanceValue();
    }
    public static void register() {
        ForgeConfig.register();
    }

    public static class ForgeConfig {
        private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
        private static final ForgeConfigSpec.ConfigValue<? extends String> START_BALANCE = BUILDER
                .comment("Starting balance for new players")
                .define("start_balance", "1000", it -> it instanceof String);
        private static BigDecimal startBalanceValue;
        public static final ForgeConfigSpec SPEC = BUILDER.build();

        public static BigDecimal getStartBalanceValue() {
            return startBalanceValue;
        }

        @SubscribeEvent
        static void onLoad(final ModConfigEvent event) {
            if (event.getConfig().getSpec() == SPEC) {
                startBalanceValue = new BigDecimal(START_BALANCE.get());
            }
        }

        @SuppressWarnings("removal")
        public static void register() {
            ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, Config.ForgeConfig.SPEC);
        }
    }

    public static class NamePoolConfig {
    }
}
