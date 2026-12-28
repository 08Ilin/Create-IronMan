package dev.ironmancreate;

import com.mojang.serialization.Codec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Persistent per-item data used by the suit systems. */
public final class SuitDataComponents {
    public static final DeferredRegister.DataComponents COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, IronManCreate.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> ARC_REACTOR_PRESSURE =
            COMPONENTS.registerComponentType("arc_reactor_pressure", builder -> builder
                    .persistent(Codec.intRange(0, ArcReactorItem.MAX_PRESSURE))
                    .networkSynchronized(ByteBufCodecs.VAR_INT));

    private SuitDataComponents() {}
}
