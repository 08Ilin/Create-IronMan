package dev.ironmancreate;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/** Arc Reactor with persistent, per-stack energy storage. */
public final class ArcReactorItem extends Item {
    public static final int MAX_ENERGY = 10_000;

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
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        int energy = getEnergy(stack);
        tooltip.add(Component.translatable("item.ironman_create.arc_reactor.energy",
                energy, MAX_ENERGY).withStyle(ChatFormatting.AQUA));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
