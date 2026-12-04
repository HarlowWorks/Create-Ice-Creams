package io.github.harlowworks.icecreams;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CreateIceCreams.MOD_ID);

    public static final Supplier<CreativeModeTab> ICE_CREAMS_TAB = CREATIVE_MODE_TAB.register("ice_creams_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack((ModItems.VANILLA_CREAM.get())))
                    .title(Component.translatable("creativetab.create_ice_creams.ice_creams"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.VANILLA_CREAM);
                        output.accept(ModItems.CHOCOLATE_CREAM);
                        output.accept(ModItems.CONE);
                        output.accept(ModItems.VANILLA_ICE_CREAM_CONE);
                        output.accept(ModItems.CHOCOLATE_ICE_CREAM_CONE);
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
