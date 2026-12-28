package dev.ironmancreate;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Crafting components and the first wearable Mark III armor prototype. */
public final class SuitItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(IronManCreate.MOD_ID);

    public static final DeferredItem<Item> ARC_REACTOR =
            ITEMS.register("arc_reactor", () -> new ArcReactorItem(new Item.Properties()
                    .stacksTo(1)
                    .component(SuitDataComponents.ARC_REACTOR_PRESSURE.get(), ArcReactorItem.MAX_PRESSURE_KPA)));
    public static final DeferredItem<Item> MARK_III_HELMET_FRAME =
            ITEMS.registerSimpleItem("mark_iii_helmet_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_CHEST_FRAME =
            ITEMS.registerSimpleItem("mark_iii_chest_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_ARM_FRAME =
            ITEMS.registerSimpleItem("mark_iii_arm_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_LEG_FRAME =
            ITEMS.registerSimpleItem("mark_iii_leg_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_BOOT_FRAME =
            ITEMS.registerSimpleItem("mark_iii_boot_frame", new Item.Properties().stacksTo(64));

    public static final DeferredItem<ArmorItem> MARK_III_HELMET =
            ITEMS.register("mark_iii_helmet", () -> new ArmorItem(
                    ArmorMaterials.IRON, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<ArmorItem> MARK_III_CHESTPLATE =
            ITEMS.register("mark_iii_chestplate", () -> new ArmorItem(
                    ArmorMaterials.IRON, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<ArmorItem> MARK_III_LEGGINGS =
            ITEMS.register("mark_iii_leggings", () -> new ArmorItem(
                    ArmorMaterials.IRON, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<ArmorItem> MARK_III_BOOTS =
            ITEMS.register("mark_iii_boots", () -> new ArmorItem(
                    ArmorMaterials.IRON, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));

    private SuitItems() {}
}
