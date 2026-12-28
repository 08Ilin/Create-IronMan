package dev.ironmancreate;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** The dedicated creative inventory tab for every IronMan Create item. */
public final class SuitCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IronManCreate.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN =
            CREATIVE_MODE_TABS.register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ironman_create.main"))
                    .icon(() -> SuitItems.ARC_REACTOR.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(SuitItems.ARC_REACTOR.get());
                        output.accept(SuitItems.SUIT_ASSEMBLY_STATION.get());
                        output.accept(SuitItems.MARK_III_HELMET_FRAME.get());
                        output.accept(SuitItems.MARK_III_CHEST_FRAME.get());
                        output.accept(SuitItems.MARK_III_ARM_FRAME.get());
                        output.accept(SuitItems.MARK_III_LOWER_BODY_FRAME.get());
                        output.accept(SuitItems.MARK_III_HELMET.get());
                        output.accept(SuitItems.MARK_III_CHESTPLATE.get());
                        output.accept(SuitItems.MARK_III_LEGGINGS.get());
                        output.accept(SuitItems.MARK_III_BOOTS.get());
                    })
                    .build());

    private SuitCreativeTabs() {}
}
