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

public record MoCMessageTwoBytes(int entityId, byte slot, byte value) implements CustomPacketPayload {

    public static final Type<MoCMessageTwoBytes> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "two_bytes"));

    public static final StreamCodec<ByteBuf, MoCMessageTwoBytes> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageTwoBytes::entityId,
            ByteBufCodecs.BYTE, MoCMessageTwoBytes::slot,
            ByteBufCodecs.BYTE, MoCMessageTwoBytes::value,
            MoCMessageTwoBytes::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageTwoBytes message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleTwoBytes(message.entityId(), message.slot(), message.value()));
    }
}
