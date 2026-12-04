package io.github.harlowworks.icecreams;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(CreateIceCreams.MOD_ID)
public class CreateIceCreams {
    public static final String MOD_ID = "create_ice_creams";

    public CreateIceCreams(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeModeTabs.CREATIVE_MODE_TAB.register(modEventBus);

        // TODO: Remake textures

    }
}
