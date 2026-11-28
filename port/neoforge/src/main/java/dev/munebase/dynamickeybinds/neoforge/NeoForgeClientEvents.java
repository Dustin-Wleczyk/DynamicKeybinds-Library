package dev.munebase.dynamickeybinds.neoforge;

import com.mojang.logging.LogUtils;
import dev.munebase.dynamickeybinds.DynamicKeyRegistryProvider;
import dev.munebase.dynamickeybinds.client.CommonClientBootstrap;
import dev.munebase.dynamickeybinds.client.CommonClientKeybindPersistence;
import dev.munebase.dynamickeybinds.client.CommonClientRuntime;
import dev.munebase.dynamickeybinds.network.AddKeybindPacket;
import dev.munebase.dynamickeybinds.network.RemoveKeybindPacket;
import dev.munebase.dynamickeybinds.network.SyncKeybindsPacket;
import dev.munebase.dynamickeybinds.network.UpdateKeybindPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;

@EventBusSubscriber(modid = NeoForgeDynamicKeybindsMod.ID, value = Dist.CLIENT)
final class NeoForgeClientEvents {
    private static final CommonClientKeybindPersistence STORAGE =
        new CommonClientKeybindPersistence(LogUtils.getLogger(), "NeoForge",
            (id, code) -> send(new UpdateKeybindPacket(id, code)));

    @SubscribeEvent
    static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> CommonClientBootstrap.initializeNetworkedRegistry(
            (id, code, category, action, display) -> send(new AddKeybindPacket(id, code, category, action, display)),
            id -> send(new RemoveKeybindPacket(id))));
    }

    @SubscribeEvent
    static void register(RegisterClientPayloadHandlersEvent event) {
        event.register(SyncKeybindsPacket.TYPE, (packet, context) -> STORAGE.handleServerSync(packet.getKeybinds()));
    }

    @SubscribeEvent
    static void tick(ClientTickEvent.Post event) {
        CommonClientRuntime.onClientTick(Minecraft.getInstance(), DynamicKeyRegistryProvider.getRegistry(),
            STORAGE::pollAndSyncDynamicKeyRebinds);
    }

    @SubscribeEvent
    static void login(ClientPlayerNetworkEvent.LoggingIn event) {
        STORAGE.onClientLogin();
    }

    @SubscribeEvent
    static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        STORAGE.onClientLogout();
    }

    private static void send(CustomPacketPayload packet) {
        var connection = Minecraft.getInstance().getConnection();
        if (connection != null && connection.hasChannel(packet.type())) {
            ClientPacketDistributor.sendToServer(packet);
        }
    }
}
