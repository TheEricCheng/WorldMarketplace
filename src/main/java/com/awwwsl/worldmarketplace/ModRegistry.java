package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.blocks.*;
import com.awwwsl.worldmarketplace.menus.*;
import lombok.val;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.awwwsl.worldmarketplace.WorldmarketplaceMod.MODID;

@SuppressWarnings("DataFlowIssue")
public class ModRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Blocks
    public static final RegistryObject<Block> SHIPMENT_BOX_BLOCK = BLOCKS.register("shipment_box", ShipmentBoxBlock::new);
    public static final RegistryObject<Block> COMMUNITY_CENTER_BLOCK = BLOCKS.register("community_center", CommunityCenterBlock::new);
    public static final RegistryObject<Block> VENDING_BOX_BLOCK = BLOCKS.register("vending_box", VendingBoxBlock::new);
    public static final RegistryObject<Block> PACKAGER_BLOCK = BLOCKS.register("packager", PackagerBlock::new);
    // Blocks

    // Items
    public static final RegistryObject<Item> SHIPMENT_BOX_ITEM = ITEMS.register("shipment_box", () -> new BlockItem(SHIPMENT_BOX_BLOCK.get(), ShipmentBoxBlock.getItemProperties()));
    public static final RegistryObject<Item> COMMUNITY_CENTER_ITEM = ITEMS.register("community_center", CommunityCenterBlock.Item::new);
    public static final RegistryObject<Item> VENDING_BOX_ITEM = ITEMS.register("vending_box", () -> new BlockItem(VENDING_BOX_BLOCK.get(), VendingBoxBlock.getItemProperties()));
    public static final RegistryObject<Item> PACKAGER_ITEM = ITEMS.register("packager", () -> new BlockItem(PACKAGER_BLOCK.get(), PackagerBlock.getItemProperties()));
    // Items

    // Block Entities
    public static final RegistryObject<BlockEntityType<ShipmentBoxBlockEntity>> SHIPMENT_BOX_BLOCK_ENTITY = BLOCK_ENTITIES.register("shipment_box", () ->
            BlockEntityType.Builder.of(ShipmentBoxBlockEntity::new, SHIPMENT_BOX_BLOCK.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShipmentBoxBlockEntity>> COMMUNITY_CENTER_ENTITY = BLOCK_ENTITIES.register("community_center", () ->
            BlockEntityType.Builder.of(ShipmentBoxBlockEntity::new).build(null));
    public static final RegistryObject<BlockEntityType<VendingBoxBlockEntity>> VENDING_BOX_BLOCK_ENTITY = BLOCK_ENTITIES.register("vending_box", () ->
            BlockEntityType.Builder.of(VendingBoxBlockEntity::new, VENDING_BOX_BLOCK.get()).build(null));
    public static final RegistryObject<BlockEntityType<PackagerBlockEntity>> PACKAGER_BLOCK_ENTITY = BLOCK_ENTITIES.register("packager", () ->
            BlockEntityType.Builder.of(PackagerBlockEntity::new).build(null));
    // Block Entities

    // Menus
    public static final RegistryObject<MenuType<ShipmentBoxMenu>> SHIPMENT_BOX_MENU_TYPE = MENUS.register("market_menu", () -> IForgeMenuType.create((containerId, inv, data) -> new ShipmentBoxMenu(containerId, inv)));
    public static final RegistryObject<MenuType<CommunityCenterMenu>> COMMUNITY_CENTER_MENU_TYPE = MENUS.register("community_center_menu", () -> IForgeMenuType.create((containerId, inv, data) -> new CommunityCenterMenu(containerId, inv)));
    public static final RegistryObject<MenuType<VendingBoxMenu>> VENDING_BOX_MENU_TYPE = MENUS.register("vending_box_menu", () -> IForgeMenuType.create((containerId, inv, data) -> new VendingBoxMenu(containerId, inv)));
    // Menus

    // Creative Tabs
    public static final RegistryObject<CreativeModeTab> MOD_CREATIVE_TAB = CREATIVE_TABS.register("world_marketplace_tab", () -> CreativeModeTab.builder()
            .title(Component.literal("World Marketplace"))
            .icon(() -> new ItemStack(SHIPMENT_BOX_ITEM.get()))
            .displayItems((params, output) -> {
                ITEMS.getEntries().forEach(item -> output.accept(item.get()));
            })
            .build());
    // Creative Tabs

    @SuppressWarnings("removal")
    public static void register() {
        val modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MENUS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }

    public static void clientRegister() {
        MenuScreens.register(SHIPMENT_BOX_MENU_TYPE.get(), ShipmentBoxScreen::new);
        MenuScreens.register(COMMUNITY_CENTER_MENU_TYPE.get(), CommunityCenterScreen::new);
        MenuScreens.register(VENDING_BOX_MENU_TYPE.get(), VendingBoxScreen::new);
    }
}
