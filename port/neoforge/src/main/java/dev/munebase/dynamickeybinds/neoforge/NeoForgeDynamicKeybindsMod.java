package dev.munebase.dynamickeybinds.neoforge;

import com.mojang.logging.LogUtils;
import dev.munebase.dynamickeybinds.neoforge.network.NeoForgeNetworking;
import dev.munebase.dynamickeybinds.network.SyncKeybindsPacket;
import dev.munebase.dynamickeybinds.server.CommonServerKeybindHandler;
import dev.munebase.dynamickeybinds.server.DynamicKeyServerApi;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@Mod(NeoForgeDynamicKeybindsMod.ID)
public final class NeoForgeDynamicKeybindsMod {
    public static final String ID = "dynamickeybinds";

    private static final CommonServerKeybindHandler SERVER = new CommonServerKeybindHandler(
        LogUtils.getLogger(), "NeoForge", (player, mappings) -> {
            if (player.connection != null && player.connection.hasChannel(SyncKeybindsPacket.TYPE)) {
                PacketDistributor.sendToPlayer(player, new SyncKeybindsPacket(mappings));
            }
        });

    public NeoForgeDynamicKeybindsMod(IEventBus bus) {
        DynamicKeyServerApi.setRegistry(SERVER);
        bus.addListener((net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent event) -> NeoForgeNetworking.register(event, SERVER));
        NeoForge.EVENT_BUS.addListener(this::onLogin);
    }

    private void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            SERVER.syncKeybindsToPlayer(player);
        }
    }
}
