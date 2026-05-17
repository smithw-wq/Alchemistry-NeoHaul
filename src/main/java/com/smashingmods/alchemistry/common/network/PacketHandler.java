package com.smashingmods.alchemistry.common.network;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.alchemistry.common.network.jei.*;
import com.smashingmods.alchemylib.api.network.AbstractPacketHandler;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class PacketHandler extends AbstractPacketHandler {

    public PacketHandler() {
    }

    @Override
    public String getModId() {
        return Alchemistry.MODID;
    }

    public void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(Alchemistry.MODID).versioned("1.1.0");

        registrar.playToServer(ToggleAutoBalanceButtonPacket.TYPE, ToggleAutoBalanceButtonPacket.STREAM_CODEC, ToggleAutoBalanceButtonPacket::handle);
        registrar.playToServer(SetRecipePacket.TYPE, SetRecipePacket.STREAM_CODEC, SetRecipePacket::handle);
        registrar.playToServer(CombinerTransferPacket.TYPE, CombinerTransferPacket.STREAM_CODEC, CombinerTransferPacket::handle);
        registrar.playToServer(CompactorTransferPacket.TYPE, CompactorTransferPacket.STREAM_CODEC, CompactorTransferPacket::handle);
        registrar.playToServer(DissolverTransferPacket.TYPE, DissolverTransferPacket.STREAM_CODEC, DissolverTransferPacket::handle);
        registrar.playToServer(FissionTransferPacket.TYPE, FissionTransferPacket.STREAM_CODEC, FissionTransferPacket::handle);
        registrar.playToServer(FusionTransferPacket.TYPE, FusionTransferPacket.STREAM_CODEC, FusionTransferPacket::handle);
        registrar.playToServer(LiquifierTransferPacket.TYPE, LiquifierTransferPacket.STREAM_CODEC, LiquifierTransferPacket::handle);
        registrar.playToServer(ToggleReactorAutoejectPacket.TYPE, ToggleReactorAutoejectPacket.STREAM_CODEC, ToggleReactorAutoejectPacket::handle);
        registrar.playToServer(SetSideConfigurationPacket.TYPE, SetSideConfigurationPacket.STREAM_CODEC, SetSideConfigurationPacket::handle);
    }
}
