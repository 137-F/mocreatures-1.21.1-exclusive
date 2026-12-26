/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import drzhark.mocreatures.MoCConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;
import java.util.UUID;

/**
 * Custom immutable Data Components for Mo' Creatures items (Minecraft 1.21.1).
 * Replaces legacy mutable ItemStack NBT tags and unsafe singleton Item fields.
 */
public final class MoCDataComponents {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MoCConstants.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> EGG_TYPE =
            DATA_COMPONENTS.registerComponentType("egg_type", builder -> builder
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<PetAmuletData>> PET_AMULET =
            DATA_COMPONENTS.registerComponentType("pet_amulet", builder -> builder
                    .persistent(PetAmuletData.CODEC)
                    .networkSynchronized(PetAmuletData.STREAM_CODEC));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<PortalDestination>> PORTAL_DESTINATION =
            DATA_COMPONENTS.registerComponentType("portal_destination", builder -> builder
                    .persistent(PortalDestination.CODEC)
                    .networkSynchronized(PortalDestination.STREAM_CODEC));

    private MoCDataComponents() {
    }

    public record PetAmuletData(
            int petId,
            int creatureType,
            float health,
            int age,
            String name,
            String spawnClass,
            boolean ghost,
            boolean rideable,
            byte armor,
            boolean adult,
            Optional<UUID> ownerId,
            String ownerName
    ) {
        public static final PetAmuletData EMPTY = new PetAmuletData(
                0, 0, 20.0F, 100, "", "", false, false, (byte) 0, true, Optional.empty(), ""
        );

        public static final Codec<PetAmuletData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.optionalFieldOf("pet_id", 0).forGetter(PetAmuletData::petId),
                Codec.INT.optionalFieldOf("creature_type", 0).forGetter(PetAmuletData::creatureType),
                Codec.FLOAT.optionalFieldOf("health", 20.0F).forGetter(PetAmuletData::health),
                Codec.INT.optionalFieldOf("age", 100).forGetter(PetAmuletData::age),
                Codec.STRING.optionalFieldOf("name", "").forGetter(PetAmuletData::name),
                Codec.STRING.optionalFieldOf("spawn_class", "").forGetter(PetAmuletData::spawnClass),
                Codec.BOOL.optionalFieldOf("ghost", false).forGetter(PetAmuletData::ghost),
                Codec.BOOL.optionalFieldOf("rideable", false).forGetter(PetAmuletData::rideable),
                Codec.BYTE.optionalFieldOf("armor", (byte) 0).forGetter(PetAmuletData::armor),
                Codec.BOOL.optionalFieldOf("adult", true).forGetter(PetAmuletData::adult),
                UUIDUtil.CODEC.optionalFieldOf("owner_id").forGetter(PetAmuletData::ownerId),
                Codec.STRING.optionalFieldOf("owner_name", "").forGetter(PetAmuletData::ownerName)
        ).apply(instance, PetAmuletData::new));

        public static final StreamCodec<FriendlyByteBuf, PetAmuletData> STREAM_CODEC = StreamCodec.of(
                (buf, data) -> {
                    buf.writeVarInt(data.petId());
                    buf.writeVarInt(data.creatureType());
                    buf.writeFloat(data.health());
                    buf.writeVarInt(data.age());
                    buf.writeUtf(data.name());
                    buf.writeUtf(data.spawnClass());
                    buf.writeBoolean(data.ghost());
                    buf.writeBoolean(data.rideable());
                    buf.writeByte(data.armor());
                    buf.writeBoolean(data.adult());
                    buf.writeOptional(data.ownerId(), (b, uuid) -> b.writeUUID(uuid));
                    buf.writeUtf(data.ownerName());
                },
                buf -> new PetAmuletData(
                        buf.readVarInt(),
                        buf.readVarInt(),
                        buf.readFloat(),
                        buf.readVarInt(),
                        buf.readUtf(),
                        buf.readUtf(),
                        buf.readBoolean(),
                        buf.readBoolean(),
                        buf.readByte(),
                        buf.readBoolean(),
                        buf.readOptional(b -> b.readUUID()),
                        buf.readUtf()
                )
        );
    }

    public record PortalDestination(BlockPos pos, ResourceKey<Level> dimension) {
        public static final Codec<PortalDestination> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockPos.CODEC.fieldOf("pos").forGetter(PortalDestination::pos),
                ResourceKey.codec(Registries.DIMENSION).fieldOf("dimension").forGetter(PortalDestination::dimension)
        ).apply(instance, PortalDestination::new));

        public static final StreamCodec<FriendlyByteBuf, PortalDestination> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, PortalDestination::pos,
                ResourceKey.streamCodec(Registries.DIMENSION), PortalDestination::dimension,
                PortalDestination::new
        );
    }
}
