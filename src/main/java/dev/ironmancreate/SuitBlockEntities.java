package dev.ironmancreate;

import dev.ironmancreate.station.SuitAssemblyStationBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SuitBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, IronManCreate.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SuitAssemblyStationBlockEntity>>
            SUIT_ASSEMBLY_STATION = BLOCK_ENTITY_TYPES.register("suit_assembly_station",
                    () -> BlockEntityType.Builder.of(SuitAssemblyStationBlockEntity::new,
                            SuitBlocks.SUIT_ASSEMBLY_STATION.get()).build(null));

    private SuitBlockEntities() {}
}
