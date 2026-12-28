package dev.ironmancreate;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(IronManCreate.MOD_ID)
public final class IronManCreate {
    public static final String MOD_ID = "ironman_create";
    public static final Logger LOGGER = LogUtils.getLogger();

    public IronManCreate(IEventBus modEventBus, ModContainer modContainer) {
        SuitItems.ITEMS.register(modEventBus);
        LOGGER.info("Iron Man: Create Engineering initialized");
    }
}
