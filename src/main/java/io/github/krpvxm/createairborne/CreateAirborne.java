package io.github.krpvxm.createairborne;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(CreateAirborne.MODID)
public class CreateAirborne {
    public static final String MODID = "createairborne";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateAirborne(IEventBus modEventBus, ModContainer modContainer) {
    }
}
