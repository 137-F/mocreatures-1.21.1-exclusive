/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.network.message;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.client.MoCClientHooks;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MoCMessageVanish(int entityId) implements CustomPacketPayload {

    public static final Type<MoCMessageVanish> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "vanish"));

    public static final StreamCodec<ByteBuf, MoCMessageVanish> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageVanish::entityId,
            MoCMessageVanish::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageVanish message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleVanish(message.entityId()));
    }
}
