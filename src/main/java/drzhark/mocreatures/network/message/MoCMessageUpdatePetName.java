/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.network.message;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.IMoCEntity;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import drzhark.mocreatures.entity.tameable.MoCPetData;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record MoCMessageUpdatePetName(int entityId, String name) implements CustomPacketPayload {

    public static final Type<MoCMessageUpdatePetName> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "update_pet_name"));

    public static final StreamCodec<ByteBuf, MoCMessageUpdatePetName> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MoCMessageUpdatePetName::entityId,
            ByteBufCodecs.STRING_UTF8, MoCMessageUpdatePetName::name,
            MoCMessageUpdatePetName::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MoCMessageUpdatePetName message, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer sender)) {
                return;
            }
            Entity entity = sender.level().getEntity(message.entityId());
            if (entity instanceof IMoCTameable tameable && entity instanceof IMoCEntity mocEntity) {
                mocEntity.setPetName(message.name());
                UUID ownerUniqueId = mocEntity.getOwnerId();

                if (ownerUniqueId != null && MoCreatures.instance.mapData != null) {
                    MoCPetData petData = MoCreatures.instance.mapData.getPetData(ownerUniqueId);
                    if (petData != null && tameable.getOwnerPetId() != -1) {
                        int id = tameable.getOwnerPetId();
                        ListTag tag = petData.getOwnerRootNBT().getList("TamedList", 10);
                        for (int i = 0; i < tag.size(); i++) {
                            CompoundTag nbt = tag.getCompound(i);
                            if (nbt.getInt("PetId") == id) {
                                nbt.putString("Name", message.name());
                                tameable.setPetName(message.name());
                            }
                        }
                        MoCreatures.instance.mapData.forceDirty();
                    }
                }
            }
        });
    }
}
