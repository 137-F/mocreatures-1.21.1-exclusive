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

public record MoCMessageHealth(int entityId, float health) implements CustomPacketPayload {

    public static final Type<MoCMessageHealth> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "health"));

    public static final StreamCodec<ByteBuf, MoCMessageHealth> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageHealth::entityId,
            ByteBufCodecs.FLOAT, MoCMessageHealth::health,
            MoCMessageHealth::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageHealth message, IPayloadContext context) {
        context.enqueueWork(() -> MoCClientHooks.handleHealth(message.entityId(), message.health()));
    }
}
