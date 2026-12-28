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
        SuitDataComponents.COMPONENTS.register(modEventBus);
        SuitBlocks.BLOCKS.register(modEventBus);
        SuitBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        SuitItems.ITEMS.register(modEventBus);
        SuitCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        LOGGER.info("Create - IronMan initialized");
    }
}
