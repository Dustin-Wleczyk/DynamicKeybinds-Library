package dev.munebase.dynamickeybinds.neoforge.network;

import dev.munebase.dynamickeybinds.network.AddKeybindPacket;
import dev.munebase.dynamickeybinds.network.RemoveKeybindPacket;
import dev.munebase.dynamickeybinds.network.SyncKeybindsPacket;
import dev.munebase.dynamickeybinds.network.UpdateKeybindPacket;
import dev.munebase.dynamickeybinds.server.CommonServerKeybindHandler;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class NeoForgeNetworking {
    private NeoForgeNetworking() {}

    public static void register(RegisterPayloadHandlersEvent event, CommonServerKeybindHandler keys) {
        var registrar = event.registrar("1").optional();
        registrar.playToClient(SyncKeybindsPacket.TYPE, SyncKeybindsPacket.STREAM_CODEC);
        registrar.playToServer(AddKeybindPacket.TYPE, AddKeybindPacket.STREAM_CODEC, (packet, context) -> {
            if (context.player() instanceof ServerPlayer player) keys.handleAddKeybind(player, packet);
        });
        registrar.playToServer(RemoveKeybindPacket.TYPE, RemoveKeybindPacket.STREAM_CODEC, (packet, context) -> {
            if (context.player() instanceof ServerPlayer player) keys.handleRemoveKeybind(player, packet);
        });
        registrar.playToServer(UpdateKeybindPacket.TYPE, UpdateKeybindPacket.STREAM_CODEC, (packet, context) -> {
            if (context.player() instanceof ServerPlayer player) keys.handleUpdateKeybind(player, packet);
        });
    }
}
