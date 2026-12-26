/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.network.message;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.entity.IMoCEntity;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MoCMessageEntityDive() implements CustomPacketPayload {

    public static final MoCMessageEntityDive INSTANCE = new MoCMessageEntityDive();

    public static final Type<MoCMessageEntityDive> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "entity_dive"));

    public static final StreamCodec<ByteBuf, MoCMessageEntityDive> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageEntityDive message, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player sender = context.player();
            if (sender != null && sender.getVehicle() instanceof IMoCEntity mocEntity) {
                mocEntity.makeEntityDive();
            }
        });
    }
}
