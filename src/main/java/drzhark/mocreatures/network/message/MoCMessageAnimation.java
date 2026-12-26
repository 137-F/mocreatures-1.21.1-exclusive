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

public record MoCMessageAnimation(int entityId, int animationType) implements CustomPacketPayload {

    public static final Type<MoCMessageAnimation> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "animation"));

    public static final StreamCodec<ByteBuf, MoCMessageAnimation> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageAnimation::entityId,
            ByteBufCodecs.VAR_INT, MoCMessageAnimation::animationType,
            MoCMessageAnimation::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageAnimation message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleAnimation(message.entityId(), message.animationType()));
    }
}
