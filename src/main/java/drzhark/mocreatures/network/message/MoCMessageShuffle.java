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

public record MoCMessageShuffle(int entityId, boolean flag) implements CustomPacketPayload {

    public static final Type<MoCMessageShuffle> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "shuffle"));

    public static final StreamCodec<ByteBuf, MoCMessageShuffle> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageShuffle::entityId,
            ByteBufCodecs.BOOL, MoCMessageShuffle::flag,
            MoCMessageShuffle::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageShuffle message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleShuffle(message.entityId(), message.flag()));
    }
}
