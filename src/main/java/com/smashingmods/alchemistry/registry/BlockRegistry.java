package com.smashingmods.alchemistry.registry;

import com.smashingmods.alchemistry.common.block.atomizer.AtomizerBlock;
import com.smashingmods.alchemistry.common.block.combiner.CombinerBlock;
import com.smashingmods.alchemistry.common.block.compactor.CompactorBlock;
import com.smashingmods.alchemistry.common.block.dissolver.DissolverBlock;
import com.smashingmods.alchemistry.common.block.fission.FissionControllerBlock;
import com.smashingmods.alchemistry.common.block.fusion.FusionControllerBlock;
import com.smashingmods.alchemistry.common.block.liquifier.LiquifierBlock;
import com.smashingmods.alchemistry.common.block.reactor.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.smashingmods.alchemistry.Alchemistry.MODID;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MODID);

    public static final DeferredHolder<Block, Block> ATOMIZER = BLOCKS.register("atomizer", () -> new AtomizerBlock());
    public static final DeferredHolder<Block, Block> COMPACTOR = BLOCKS.register("compactor", () -> new CompactorBlock());
    public static final DeferredHolder<Block, Block> COMBINER = BLOCKS.register("combiner", () -> new CombinerBlock());
    public static final DeferredHolder<Block, Block> DISSOLVER = BLOCKS.register("dissolver", () -> new DissolverBlock());
    public static final DeferredHolder<Block, Block> LIQUIFIER = BLOCKS.register("liquifier", () -> new LiquifierBlock());

    public static final DeferredHolder<Block, Block> FISSION_CONTROLLER = BLOCKS.register("fission_chamber_controller", () -> new FissionControllerBlock());
    public static final DeferredHolder<Block, Block> FUSION_CONTROLLER = BLOCKS.register("fusion_chamber_controller", () -> new FusionControllerBlock());
    public static final DeferredHolder<Block, RotatedPillarBlock> FISSION_CORE = BLOCKS.register("fission_core", () -> new ReactorCoreBlock());
    public static final DeferredHolder<Block, RotatedPillarBlock> FUSION_CORE = BLOCKS.register("fusion_core", () -> new ReactorCoreBlock());
    public static final DeferredHolder<Block, Block> REACTOR_CASING = BLOCKS.register("reactor_casing", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0f)));
    public static final DeferredHolder<Block, Block> REACTOR_GLASS = BLOCKS.register("reactor_glass", () -> new ReactorGlassBlock());
    public static final DeferredHolder<Block, Block> REACTOR_ENERGY = BLOCKS.register("reactor_energy", () -> new ReactorEnergyBlock());
    public static final DeferredHolder<Block, Block> REACTOR_INPUT = BLOCKS.register("reactor_input", () -> new ReactorInputBlock());
    public static final DeferredHolder<Block, Block> REACTOR_OUTPUT = BLOCKS.register("reactor_output", () -> new ReactorOutputBlock());

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
