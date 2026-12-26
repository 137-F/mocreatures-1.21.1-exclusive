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

public record MoCMessageAttachedEntity(int sourceEntityId, int targetEntityId) implements CustomPacketPayload {

    public static final Type<MoCMessageAttachedEntity> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "attached_entity"));

    public static final StreamCodec<ByteBuf, MoCMessageAttachedEntity> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageAttachedEntity::sourceEntityId,
            ByteBufCodecs.VAR_INT, MoCMessageAttachedEntity::targetEntityId,
            MoCMessageAttachedEntity::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageAttachedEntity message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleAttachedEntity(message.sourceEntityId(), message.targetEntityId()));
    }
}
