package io.github.harlowworks.icecreams;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.swing.*;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems((CreateIceCreams.MOD_ID));

    public static final DeferredItem<Item> VANILLA_CREAM = ITEMS.register("vanilla_cream",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CREAM)));

    public static final DeferredItem<Item> CHOCOLATE_CREAM = ITEMS.register("chocolate_cream",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CREAM)));
}
