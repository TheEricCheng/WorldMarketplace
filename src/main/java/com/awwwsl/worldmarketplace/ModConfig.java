package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.*;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import lombok.Getter;
import lombok.val;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.loading.FMLPaths;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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
    public static void onReload(final ModConfigEvent.Reloading event) {
        onLoadInternal(event);
    }
    @SubscribeEvent
    public static void onLoad(final ModConfigEvent.Loading event) {
        onLoadInternal(event);
    }
    private static void onLoadInternal(final ModConfigEvent event) {
        if(event.getConfig().getModId().equals(WorldmarketplaceMod.MODID)) {
            try {
                ForgeConfig.onLoad(event);
                NamePoolConfig.onLoad(event);
                MarketConfig.onLoad(event);
            } catch(Exception ex) {
                WorldmarketplaceMod.LOGGER.error("Error loading config", ex);
                throw new RuntimeException(ex);
            }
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
        @NotNull
        public static List<MarketTemplate> marketTemplate = new ArrayList<>();
        @NotNull
        public static List<ItemTradeTemplate> itemTradeTemplates = new ArrayList<>();
        @NotNull
        public static List<FluidTradeTemplate> fluidTradeTemplates = new ArrayList<>();
        public static final File MARKET_CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("worldmarketplace").resolve("markets.json").toFile();
        public static final File ITEM_TRADE_CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("worldmarketplace").resolve("item_trades.json").toFile();
        public static final File FLUID_TRADE_CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("worldmarketplace").resolve("fluid_trades.json").toFile();

        @SuppressWarnings("Convert2Diamond")
        public static void onLoad(final ModConfigEvent event) {
            try(
                    val marketFileReader = new FileReader(MARKET_CONFIG_FILE);
                    val itemTradeFileReader = new FileReader(ITEM_TRADE_CONFIG_FILE);
                    val fluidTradeFileReader = new FileReader(FLUID_TRADE_CONFIG_FILE);
                    JsonReader marketReader = new JsonReader(marketFileReader);
                    JsonReader itemTradeReader = new JsonReader(itemTradeFileReader);
                    JsonReader fluidTradeReader = new JsonReader(fluidTradeFileReader);
            ) {
                marketTemplate.clear();
                itemTradeTemplates.clear();
                fluidTradeTemplates.clear();
                val markets = WorldmarketplaceMod.GSON.fromJson(marketReader, new TypeToken<List<MarketTemplate>>(){});
                if (markets != null && !markets.isEmpty()) {
                    marketTemplate.addAll(markets);
                } else {
                    WorldmarketplaceMod.LOGGER.warn("No market found in {}, this may indicate a corrupted config.", MARKET_CONFIG_FILE);
                }

                val itemTrades = WorldmarketplaceMod.GSON.fromJson(itemTradeReader, new TypeToken<List<ItemTradeTemplate>>(){});
                val fluidTrades = WorldmarketplaceMod.GSON.fromJson(fluidTradeReader, new TypeToken<List<FluidTradeTemplate>>(){});
                if (itemTrades != null && !itemTrades.isEmpty()) {
                    itemTradeTemplates.addAll(itemTrades);
                } else {
                    WorldmarketplaceMod.LOGGER.warn("No trades found in {}, this may indicate a corrupted config.", ITEM_TRADE_CONFIG_FILE.getAbsolutePath());
                }
                if(fluidTrades != null && !fluidTrades.isEmpty()) {
                    fluidTradeTemplates.addAll(fluidTrades);
                } else {
                    WorldmarketplaceMod.LOGGER.warn("No trades found in {}, this may indicate a corrupted config.", FLUID_TRADE_CONFIG_FILE.getAbsolutePath());
                }
            } catch(JsonSyntaxException | JsonIOException | IOException ex) {
                handleOnLoadException(ex);
            }
            ensureNoDuplicateIds();
        }

        private static void ensureNoDuplicateIds() {
            itemTradeTemplates = itemTradeTemplates.stream()
                    .filter(distinctBy(ItemTradeTemplate::getId))
                    .collect(Collectors.toCollection(ArrayList::new));
            fluidTradeTemplates = fluidTradeTemplates.stream()
                    .filter(distinctBy(FluidTradeTemplate::getId))
                    .collect(Collectors.toCollection(ArrayList::new));
        }

        private static <T> Predicate<T> distinctBy(Function<? super T, ?> keyExtractor) {
            Set<Object> seen = Collections.newSetFromMap(new ConcurrentHashMap<>());
            return t -> seen.add(keyExtractor.apply(t));
        }

        private static void handleOnLoadException(Exception ex) {
            if(ex instanceof FileNotFoundException || ex.getCause() instanceof FileNotFoundException ) {
                if (!MARKET_CONFIG_FILE.exists() &&
                        !ITEM_TRADE_CONFIG_FILE.exists() &&
                        !FLUID_TRADE_CONFIG_FILE.exists()) {
                    WorldmarketplaceMod.LOGGER.info("No market config files found, creating default ones");
                    marketTemplate = MarketTemplate.newDefault();
                    itemTradeTemplates.clear();
                    itemTradeTemplates.addAll(ItemTradeTemplate.newDefault());
                    fluidTradeTemplates.clear();
                    fluidTradeTemplates.addAll(FluidTradeTemplate.newDefault());
                    save();
                }
                return;
            }

            WorldmarketplaceMod.LOGGER.error("Error loading market config, falling back to blank.", ex);
            marketTemplate.clear();
            itemTradeTemplates.clear();
            fluidTradeTemplates.clear();
        }

        public static void save() {
            try(val marketFileWriter = new FileWriter(MARKET_CONFIG_FILE);
                val jsonWriter = WorldmarketplaceMod.GSON.newJsonWriter(marketFileWriter);
            ) {
                WorldmarketplaceMod.GSON.toJson(marketTemplate, new TypeToken<List<MarketTemplate>>(){}.getType(), jsonWriter);
            } catch (IOException e) {
                WorldmarketplaceMod.LOGGER.error("Error saving market config", e);
            }
            try(val itemTradeFileWriter = new FileWriter(ITEM_TRADE_CONFIG_FILE);
                val itemJsonWriter = WorldmarketplaceMod.GSON.newJsonWriter(itemTradeFileWriter);
            ) {
                WorldmarketplaceMod.GSON.toJson(itemTradeTemplates, new TypeToken<List<ItemTradeTemplate>>(){}.getType(), itemJsonWriter);
            } catch (IOException e) {
                WorldmarketplaceMod.LOGGER.error("Error saving item trade config", e);
            }
            try(val fluidTradeFileWriter = new FileWriter(FLUID_TRADE_CONFIG_FILE);
                val fluidJsonWriter = WorldmarketplaceMod.GSON.newJsonWriter(fluidTradeFileWriter);
            ) {
                WorldmarketplaceMod.GSON.toJson(fluidTradeTemplates, new TypeToken<List<FluidTradeTemplate>>(){}.getType(), fluidJsonWriter);
            } catch (IOException e) {
                WorldmarketplaceMod.LOGGER.error("Error saving fluid trade config", e);
            }
        }
    }
}
