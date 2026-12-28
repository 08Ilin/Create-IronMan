package dev.ironmancreate;

import dev.ironmancreate.station.SuitAssemblyStationBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SuitBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(IronManCreate.MOD_ID);

    public static final DeferredBlock<SuitAssemblyStationBlock> SUIT_ASSEMBLY_STATION =
            BLOCKS.registerBlock("suit_assembly_station", SuitAssemblyStationBlock::new,
                    BlockBehaviour.Properties.of().strength(5.0F, 10.0F)
                            .noOcclusion().requiresCorrectToolForDrops());

    private SuitBlocks() {}
}
