package dev.ironmancreate;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Arc Reactor with persistent energy storage.
 * Energy is displayed using Minecraft's standard item durability bar.
 */
public final class ArcReactorItem extends Item {
    public static final int MAX_ENERGY = 10_000;
    private static final int ENERGY_BAR_COLOR = 0x28D7FF;

    public ArcReactorItem(Properties properties) {
        super(properties);
    }

    public static int getEnergy(ItemStack stack) {
        return stack.getOrDefault(SuitDataComponents.ARC_REACTOR_ENERGY.get(), 0);
    }

    /** Adds energy and returns the amount actually accepted. */
    public static int receiveEnergy(ItemStack stack, int amount) {
        if (amount <= 0 || !stack.is(SuitItems.ARC_REACTOR.get())) {
            return 0;
        }

        int current = getEnergy(stack);
        int accepted = Math.min(amount, MAX_ENERGY - current);
        if (accepted > 0) {
            stack.set(SuitDataComponents.ARC_REACTOR_ENERGY.get(), current + accepted);
        }
        return accepted;
    }

    /** Extracts energy and returns the amount actually removed. */
    public static int extractEnergy(ItemStack stack, int amount) {
        if (amount <= 0 || !stack.is(SuitItems.ARC_REACTOR.get())) {
            return 0;
        }

        int current = getEnergy(stack);
        int extracted = Math.min(amount, current);
        if (extracted > 0) {
            stack.set(SuitDataComponents.ARC_REACTOR_ENERGY.get(), current - extracted);
        }
        return extracted;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13.0F * getEnergy(stack) / MAX_ENERGY);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return ENERGY_BAR_COLOR;
    }
}
