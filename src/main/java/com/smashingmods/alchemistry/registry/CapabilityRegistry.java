package com.smashingmods.alchemistry.registry;

import com.smashingmods.alchemistry.common.block.atomizer.AtomizerBlockEntity;
import com.smashingmods.alchemistry.common.block.combiner.CombinerBlockEntity;
import com.smashingmods.alchemistry.common.block.compactor.CompactorBlockEntity;
import com.smashingmods.alchemistry.common.block.dissolver.DissolverBlockEntity;
import com.smashingmods.alchemistry.common.block.fission.FissionControllerBlockEntity;
import com.smashingmods.alchemistry.common.block.fusion.FusionControllerBlockEntity;
import com.smashingmods.alchemistry.common.block.liquifier.LiquifierBlockEntity;
import com.smashingmods.alchemistry.common.block.reactor.ReactorEnergyBlockEntity;
import com.smashingmods.alchemistry.common.block.reactor.ReactorInputBlockEntity;
import com.smashingmods.alchemistry.common.block.reactor.ReactorOutputBlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import static com.smashingmods.alchemistry.Alchemistry.MODID;

@EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD)
public class CapabilityRegistry {

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        // Atomizer
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.ATOMIZER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, BlockEntityRegistry.ATOMIZER_BLOCK_ENTITY.get(), (be, side) -> be.getFluidStorage());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.ATOMIZER_BLOCK_ENTITY.get(), (be, side) -> be.getOutputHandler());

        // Combiner
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.COMBINER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.COMBINER_BLOCK_ENTITY.get(), (be, side) -> be.getCombinedSlotHandler().getView(side));

        // Compactor
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.COMPACTOR_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.COMPACTOR_BLOCK_ENTITY.get(), (be, side) -> be.getCombinedSlotHandler().getView(side));

        // Dissolver
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.DISSOLVER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.DISSOLVER_BLOCK_ENTITY.get(), (be, side) -> be.getCombinedSlotHandler().getView(side));

        // Liquifier
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.LIQUIFIER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, BlockEntityRegistry.LIQUIFIER_BLOCK_ENTITY.get(), (be, side) -> be.getFluidStorage());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.LIQUIFIER_BLOCK_ENTITY.get(), (be, side) -> be.getInputHandler());

        // Fission
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.FISSION_CONTROLLER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.FISSION_CONTROLLER_BLOCK_ENTITY.get(), (be, side) -> be.getCombinedSlotHandler().getView(side));

        // Fusion
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.FUSION_CONTROLLER_BLOCK_ENTITY.get(), (be, side) -> be.getEnergyHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.FUSION_CONTROLLER_BLOCK_ENTITY.get(), (be, side) -> be.getCombinedSlotHandler().getView(side));

        // Reactor Proxies
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BlockEntityRegistry.REACTOR_ENERGY_BLOCK_ENTITY.get(), (be, side) -> be.getController() != null ? be.getController().getEnergyHandler() : null);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.REACTOR_INPUT_BLOCK_ENTITY.get(), (be, side) -> be.getController() != null ? be.getController().getInputHandler() : null);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BlockEntityRegistry.REACTOR_OUTPUT_BLOCK_ENTITY.get(), (be, side) -> be.getController() != null ? be.getController().getOutputHandler() : null);
    }
}
