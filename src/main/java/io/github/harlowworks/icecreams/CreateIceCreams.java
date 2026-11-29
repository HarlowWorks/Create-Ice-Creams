package io.github.harlowworks.icecreams;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(CreateIceCreams.MOD_ID)
public class CreateIceCreams {
    public static final String MOD_ID = "create_ice_creams";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateIceCreams(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);

    }
}
