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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MoCMessageEntityJump() implements CustomPacketPayload {

    public static final MoCMessageEntityJump INSTANCE = new MoCMessageEntityJump();

    public static final Type<MoCMessageEntityJump> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "entity_jump"));

    public static final StreamCodec<ByteBuf, MoCMessageEntityJump> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageEntityJump message, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player sender = context.player();
            if (sender != null) {
                Entity vehicle = sender.getVehicle();
                if (vehicle instanceof IMoCEntity mocEntity) {
                    mocEntity.makeEntityJump();
                }
            }
        });
    }
}
