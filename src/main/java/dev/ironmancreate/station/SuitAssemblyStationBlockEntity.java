package dev.ironmancreate.station;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.ironmancreate.SuitBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class SuitAssemblyStationBlockEntity extends KineticBlockEntity {
    private static final float STRESS_IMPACT = 4.0F;

    public SuitAssemblyStationBlockEntity(BlockPos pos, BlockState state) {
        super(SuitBlockEntities.SUIT_ASSEMBLY_STATION.get(), pos, state);
    }

    @Override
    public float calculateStressApplied() {
        lastStressApplied = STRESS_IMPACT;
        return STRESS_IMPACT;
    }

    public float getInputRPM() {
        return getSpeed();
    }

    public boolean isReadyForAssembly() {
        return Math.abs(getSpeed()) >= 1.0F
                && isSpeedRequirementFulfilled()
                && !isOverStressed();
    }
}
