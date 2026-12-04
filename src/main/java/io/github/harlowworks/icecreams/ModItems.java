package io.github.harlowworks.icecreams;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems((CreateIceCreams.MOD_ID));

    public static final DeferredItem<Item> VANILLA_CREAM = ITEMS.register("vanilla_cream",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CREAM)));

    public static final DeferredItem<Item> CHOCOLATE_CREAM = ITEMS.register("chocolate_cream",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CREAM)));

    public static final DeferredItem<Item> CONE = ITEMS.register("cone",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CONE)));

    public static final DeferredItem<Item> VANILLA_ICE_CREAM_CONE = ITEMS.register("vanilla_ice_cream_cone",
            () -> new Item(new Item.Properties().food(ModFoodProperties.ICE_CREAM_CONE)));

    public static final DeferredItem<Item> CHOCOLATE_ICE_CREAM_CONE = ITEMS.register("chocolate_ice_cream_cone",
            () -> new Item(new Item.Properties().food(ModFoodProperties.ICE_CREAM_CONE)));

}
