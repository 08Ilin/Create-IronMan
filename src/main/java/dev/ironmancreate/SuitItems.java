package dev.ironmancreate;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Crafting components, wearable Mark III armor, and the Create-powered workstation. */
public final class SuitItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(IronManCreate.MOD_ID);

    public static final DeferredItem<Item> ARC_REACTOR =
            ITEMS.register("arc_reactor", () -> new ArcReactorItem(new Item.Properties()
                    .stacksTo(1)
                    .component(SuitDataComponents.ARC_REACTOR_ENERGY.get(), ArcReactorItem.MAX_ENERGY)));
    public static final DeferredItem<Item> MARK_III_HELMET_FRAME =
            ITEMS.registerSimpleItem("mark_iii_helmet_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_CHEST_FRAME =
            ITEMS.registerSimpleItem("mark_iii_chest_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_ARM_FRAME =
            ITEMS.registerSimpleItem("mark_iii_arm_frame", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> MARK_III_LOWER_BODY_FRAME =
            ITEMS.registerSimpleItem("mark_iii_lower_body_frame", new Item.Properties().stacksTo(64));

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

    public static final DeferredItem<BlockItem> SUIT_ASSEMBLY_STATION =
            ITEMS.register("suit_assembly_station", () -> new BlockItem(
                    SuitBlocks.SUIT_ASSEMBLY_STATION.get(), new Item.Properties()));

    private SuitItems() {}
}
