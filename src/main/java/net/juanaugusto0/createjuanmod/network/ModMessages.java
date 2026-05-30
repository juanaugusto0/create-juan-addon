package net.juanaugusto0.createjuanmod.network;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModMessages {
    private static SimpleChannel INSTANCE;
    private static int packetId = 0;

    private static int id() {
        return packetId++;
    }

    public static void register() {
        SimpleChannel net = NetworkRegistry.ChannelBuilder
                .named(new ResourceLocation(CreateJuanMod.MOD_ID, "messages"))
                .networkProtocolVersion(() -> "1.0")
                .clientAcceptedVersions(s -> true)
                .serverAcceptedVersions(s -> true)
                .simpleChannel();

        INSTANCE = net;

        net.messageBuilder(ClientboundStartMinigamePacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(ClientboundStartMinigamePacket::new)
                .encoder(ClientboundStartMinigamePacket::toBytes)
                .consumerMainThread(ClientboundStartMinigamePacket::handle)
                .add();

        net.messageBuilder(ServerboundHitAttemptPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ServerboundHitAttemptPacket::new)
                .encoder(ServerboundHitAttemptPacket::toBytes)
                .consumerMainThread(ServerboundHitAttemptPacket::handle)
                .add();

        net.messageBuilder(ClientboundAnvilUpdatePacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(ClientboundAnvilUpdatePacket::new)
                .encoder(ClientboundAnvilUpdatePacket::toBytes)
                .consumerMainThread(ClientboundAnvilUpdatePacket::handle)
                .add();
    }

    public static <MSG> void sendToPlayer(MSG message, net.minecraft.server.level.ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static <MSG> void sendToServer(MSG message) {
        INSTANCE.sendToServer(message);
    }

    public static <MSG> void sendToClientsTrackingBlock(MSG message, ServerLevel level, BlockPos pos) {
        INSTANCE.send(PacketDistributor.TRACKING_CHUNK.with(() -> level.getChunkAt(pos)), message);
    }
}