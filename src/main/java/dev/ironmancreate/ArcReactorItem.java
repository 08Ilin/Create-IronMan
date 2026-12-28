package dev.ironmancreate;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/**
 * Arc Reactor pressure vessel.
 * Pressure is stored per item in kPa; 1,000 kPa equals 10 bar.
 */
public final class ArcReactorItem extends Item {
    public static final int MAX_PRESSURE_KPA = 1_000;
    public static final int MAX_PRESSURE = MAX_PRESSURE_KPA;

    public ArcReactorItem(Properties properties) {
        super(properties);
    }

    public static int getPressureKpa(ItemStack stack) {
        return stack.getOrDefault(SuitDataComponents.ARC_REACTOR_PRESSURE.get(), 0);
    }

    /** Adds pressure and returns the amount of kPa accepted. */
    public static int receivePressure(ItemStack stack, int amountKpa) {
        if (amountKpa <= 0 || !stack.is(SuitItems.ARC_REACTOR.get())) {
            return 0;
        }

        int current = getPressureKpa(stack);
        int accepted = Math.min(amountKpa, MAX_PRESSURE_KPA - current);
        if (accepted > 0) {
            stack.set(SuitDataComponents.ARC_REACTOR_PRESSURE.get(), current + accepted);
        }
        return accepted;
    }

    /** Releases pressure and returns the amount of kPa removed. */
    public static int releasePressure(ItemStack stack, int amountKpa) {
        if (amountKpa <= 0 || !stack.is(SuitItems.ARC_REACTOR.get())) {
            return 0;
        }

        int current = getPressureKpa(stack);
        int released = Math.min(amountKpa, current);
        if (released > 0) {
            stack.set(SuitDataComponents.ARC_REACTOR_PRESSURE.get(), current - released);
        }
        return released;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        int pressure = getPressureKpa(stack);
        int barTimesTen = pressure / 100;
        tooltip.add(Component.translatable("item.ironman_create.arc_reactor.pressure",
                pressure, MAX_PRESSURE_KPA, barTimesTen / 10, barTimesTen % 10)
                .withStyle(ChatFormatting.AQUA));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
