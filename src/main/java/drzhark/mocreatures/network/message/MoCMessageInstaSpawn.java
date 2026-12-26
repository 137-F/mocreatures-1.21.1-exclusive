/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.network.message;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.MoCreatures;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MoCMessageInstaSpawn(int entityId, int numberToSpawn) implements CustomPacketPayload {

    public static final Type<MoCMessageInstaSpawn> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "insta_spawn"));

    public static final StreamCodec<ByteBuf, MoCMessageInstaSpawn> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageInstaSpawn::entityId,
            ByteBufCodecs.VAR_INT, MoCMessageInstaSpawn::numberToSpawn,
            MoCMessageInstaSpawn::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageInstaSpawn message, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer sender)) {
                return;
            }
            if ((MoCreatures.proxy.getProxyMode() == 1 && MoCreatures.proxy.allowInstaSpawn) || MoCreatures.proxy.getProxyMode() == 2) {
                MoCTools.spawnNearPlayer(sender, message.entityId(), message.numberToSpawn());
                if (MoCreatures.proxy.debug) {
                    MoCreatures.LOGGER.info("Player {} used MoC instaspawner and got {} creatures spawned",
                            sender.getName().getString(), message.numberToSpawn());
                }
            } else if (MoCreatures.proxy.debug) {
                MoCreatures.LOGGER.info("Player {} tried to use MoC instaspawner, but allowInstaSpawn is {}",
                        sender.getName().getString(), MoCreatures.proxy.allowInstaSpawn);
            }
        });
    }
}
