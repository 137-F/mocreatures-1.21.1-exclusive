/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.network;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.network.message.*;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = MoCConstants.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class MoCMessageHandler {

    private static final String PROTOCOL_VERSION = "1";

    private MoCMessageHandler() {
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);

        // Server -> Client payloads
        registrar.playToClient(MoCMessageAnimation.TYPE, MoCMessageAnimation.STREAM_CODEC, MoCMessageAnimation::handle);
        registrar.playToClient(MoCMessageAppear.TYPE, MoCMessageAppear.STREAM_CODEC, MoCMessageAppear::handle);
        registrar.playToClient(MoCMessageAttachedEntity.TYPE, MoCMessageAttachedEntity.STREAM_CODEC, MoCMessageAttachedEntity::handle);
        registrar.playToClient(MoCMessageExplode.TYPE, MoCMessageExplode.STREAM_CODEC, MoCMessageExplode::handle);
        registrar.playToClient(MoCMessageHealth.TYPE, MoCMessageHealth.STREAM_CODEC, MoCMessageHealth::handle);
        registrar.playToClient(MoCMessageHeart.TYPE, MoCMessageHeart.STREAM_CODEC, MoCMessageHeart::handle);
        registrar.playToClient(MoCMessageNameGUI.TYPE, MoCMessageNameGUI.STREAM_CODEC, MoCMessageNameGUI::handle);
        registrar.playToClient(MoCMessageShuffle.TYPE, MoCMessageShuffle.STREAM_CODEC, MoCMessageShuffle::handle);
        registrar.playToClient(MoCMessageTwoBytes.TYPE, MoCMessageTwoBytes.STREAM_CODEC, MoCMessageTwoBytes::handle);
        registrar.playToClient(MoCMessageVanish.TYPE, MoCMessageVanish.STREAM_CODEC, MoCMessageVanish::handle);

        // Client -> Server payloads
        registrar.playToServer(MoCMessageEntityDive.TYPE, MoCMessageEntityDive.STREAM_CODEC, MoCMessageEntityDive::handle);
        registrar.playToServer(MoCMessageEntityJump.TYPE, MoCMessageEntityJump.STREAM_CODEC, MoCMessageEntityJump::handle);
        registrar.playToServer(MoCMessageInstaSpawn.TYPE, MoCMessageInstaSpawn.STREAM_CODEC, MoCMessageInstaSpawn::handle);
        registrar.playToServer(MoCMessageUpdatePetName.TYPE, MoCMessageUpdatePetName.STREAM_CODEC, MoCMessageUpdatePetName::handle);
    }

    public static void sendToNear(Entity entity, double radius, CustomPacketPayload payload) {
        if (entity != null && entity.level() instanceof ServerLevel serverLevel) {
            PacketDistributor.sendToPlayersNear(serverLevel, null, entity.getX(), entity.getY(), entity.getZ(), radius, payload);
        }
    }

    public static void sendToNear(ServerLevel level, double x, double y, double z, double radius, CustomPacketPayload payload) {
        if (level != null) {
            PacketDistributor.sendToPlayersNear(level, null, x, y, z, radius, payload);
        }
    }

    public static void sendToTracking(Entity entity, CustomPacketPayload payload) {
        if (entity != null && !entity.level().isClientSide()) {
            PacketDistributor.sendToPlayersTrackingEntity(entity, payload);
        }
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        if (player != null) {
            PacketDistributor.sendToPlayer(player, payload);
        }
    }

    public static void sendToServer(CustomPacketPayload payload) {
        PacketDistributor.sendToServer(payload);
    }

    public static void sendToDimension(ServerLevel level, CustomPacketPayload payload) {
        if (level != null) {
            PacketDistributor.sendToPlayersInDimension(level, payload);
        }
    }
}
