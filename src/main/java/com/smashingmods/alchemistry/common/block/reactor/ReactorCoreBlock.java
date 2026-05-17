package com.smashingmods.alchemistry.common.block.reactor;

import com.smashingmods.alchemylib.api.blockentity.power.PowerState;
import com.smashingmods.alchemylib.api.blockentity.power.PowerStateProperty;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;
import com.mojang.serialization.MapCodec;

import java.util.Objects;

public class ReactorCoreBlock extends RotatedPillarBlock {

    public static final MapCodec<ReactorCoreBlock> CODEC = simpleCodec(p -> new ReactorCoreBlock());

    public ReactorCoreBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(2.0f)
                .lightLevel(state -> state.getValue(PowerStateProperty.POWER_STATE) == PowerState.ON ? 15 : 0));
    }

    @Override
    public MapCodec<? extends RotatedPillarBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(PowerStateProperty.POWER_STATE);
        super.createBlockStateDefinition(pBuilder);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return Objects.requireNonNull(super.getStateForPlacement(pContext)).setValue(PowerStateProperty.POWER_STATE, PowerState.OFF);
    }
}
