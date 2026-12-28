package dev.ironmancreate;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Initial component registry. These are crafting components, not wearable armor yet. */
public final class SuitItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(IronManCreate.MOD_ID);

    public static final DeferredItem<Item> ARC_REACTOR =
            ITEMS.registerSimpleItem("arc_reactor", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> MARK_III_HELMET_FRAME =
            ITEMS.registerSimpleItem("mark_iii_helmet_frame", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> MARK_III_CHEST_FRAME =
            ITEMS.registerSimpleItem("mark_iii_chest_frame", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> MARK_III_ARM_FRAME =
            ITEMS.registerSimpleItem("mark_iii_arm_frame", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> MARK_III_LEG_FRAME =
            ITEMS.registerSimpleItem("mark_iii_leg_frame", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> MARK_III_BOOT_FRAME =
            ITEMS.registerSimpleItem("mark_iii_boot_frame", new Item.Properties().stacksTo(1));

    private SuitItems() {}
}
