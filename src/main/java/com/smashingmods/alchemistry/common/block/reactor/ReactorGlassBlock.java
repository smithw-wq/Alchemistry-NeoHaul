package com.smashingmods.alchemistry.common.block.reactor;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import com.mojang.serialization.MapCodec;

public class ReactorGlassBlock extends Block {
    public static final MapCodec<ReactorGlassBlock> CODEC = simpleCodec(p -> new ReactorGlassBlock());

    public ReactorGlassBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(2.0f));
    }

    @Override
    protected MapCodec<? extends ReactorGlassBlock> codec() {
        return CODEC;
    }
}
