package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.blocks.ShipmentBox;
import com.awwwsl.worldmarketplace.menus.ShipmentBoxMenu;
import lombok.val;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.awwwsl.worldmarketplace.WorldmarketplaceMod.MODID;

public class ModRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MODID);

    // Blocks
    public static final RegistryObject<Block> SHIPMENT_BOX_BLOCK = BLOCKS.register("shipment_box", ShipmentBox::new);
    // Blocks

    // Items
    public static final RegistryObject<Item> SHIPMENT_BOX_ITEM = ITEMS.register("shipment_Box", () -> new BlockItem(SHIPMENT_BOX_BLOCK.get(), ShipmentBox.getItemProperties()));
    // Items

    // Block Entities
    @SuppressWarnings("DataFlowIssue")
    public static final RegistryObject<BlockEntityType<?>> SHIPMENT_BOX_BLOCK_ENTITY = BLOCK_ENTITIES.register("shipment_box", () ->
            BlockEntityType.Builder.of(null, SHIPMENT_BOX_BLOCK.get()).build(null));
    // Block Entities

    // Menus
    public static final RegistryObject<MenuType<?>> SHIPMENT_BOX_MENU_TYPE = MENUS.register("market_menu", () -> IForgeMenuType.create((windowId, inv, data) -> new ShipmentBoxMenu(windowId)));
    // Menus

    @SuppressWarnings("removal")
    public static void register() {
        val modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MENUS.register(modEventBus);
    }

    public static void clientRegister() {

    }
}
