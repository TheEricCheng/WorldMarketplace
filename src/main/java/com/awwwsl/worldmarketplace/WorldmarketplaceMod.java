package com.awwwsl.worldmarketplace;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Random;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(WorldmarketplaceMod.MODID)
public class WorldmarketplaceMod {
    public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#,##0.00");
    public static MathContext MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_EVEN);
    public static Random RANDOM = new Random();
    public static Gson GSON = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
    public static EconomyManager GLOBAL_ECONOMY_MANAGER = new EconomyManager();
    public static final String MODID = "worldmarketplace";
    public static final Logger LOGGER = LogUtils.getLogger();
    public WorldmarketplaceMod() {
        ModConfig.register();
        ModRegistry.register();
        ModNetwork.register();
    }
}
