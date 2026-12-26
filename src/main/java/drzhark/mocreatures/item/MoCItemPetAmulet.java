/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.hunter.MoCEntityBigCat;
import drzhark.mocreatures.entity.neutral.MoCEntityKitty;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import drzhark.mocreatures.entity.tameable.MoCPetData;
import drzhark.mocreatures.init.MoCDataComponents;
import drzhark.mocreatures.init.MoCDataComponents.PetAmuletData;
import drzhark.mocreatures.init.MoCItems;
import drzhark.mocreatures.network.MoCMessageHandler;
import drzhark.mocreatures.network.message.MoCMessageAppear;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Stateless Pet Amulet / Full Fish Net backed by immutable {@link MoCDataComponents#PET_AMULET}.
 */
public class MoCItemPetAmulet extends MoCItem {

    private final int amuletType;

    public MoCItemPetAmulet(Item.Properties properties) {
        this(properties, 0);
    }

    public MoCItemPetAmulet(Item.Properties properties, int type) {
        super(properties.stacksTo(1));
        this.amuletType = type;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        final ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.pass(stack);
        }

        PetAmuletData data = stack.get(MoCDataComponents.PET_AMULET.get());
        if (data == null || data.spawnClass().isEmpty()) {
            return InteractionResultHolder.success(stack);
        }

        double dist = 1D;
        double newPosY = player.getY();
        double newPosX = player.getX() - (dist * Mth.cos((MoCTools.realAngle(player.getYRot() - 90F)) / 57.29578F));
        double newPosZ = player.getZ() - (dist * Mth.sin((MoCTools.realAngle(player.getYRot() - 90F)) / 57.29578F));

        ItemStack emptyAmulet = this.amuletType == 1
                ? new ItemStack(MoCItems.PET_AMULET.get(), 1)
                : new ItemStack(MoCItems.FISH_NET.get(), 1);

        if (!level.isClientSide) {
            try {
                String formattedClass = data.spawnClass().replace(MoCConstants.MOD_PREFIX, "").toLowerCase();
                switch (formattedClass) {
                    case "mochorse" -> formattedClass = "wildhorse";
                    case "petmanticore" -> formattedClass = "manticorepet";
                    default -> {
                    }
                }

                Optional<EntityType<?>> entityType = EntityType.byString(MoCConstants.MOD_PREFIX + formattedClass);
                if (entityType.isEmpty()) {
                    return InteractionResultHolder.fail(stack);
                }

                Entity created = entityType.get().create(level);
                if (created instanceof Mob entity && entity instanceof IMoCTameable storedCreature) {
                    entity.setPos(newPosX, newPosY, newPosZ);
                    storedCreature.setTypeMoC(data.creatureType());
                    storedCreature.setTamed(true);
                    storedCreature.setPetName(data.name());
                    storedCreature.setOwnerPetId(data.petId());
                    storedCreature.setOwnerId(player.getUUID());
                    entity.setHealth(Math.max(1.0F, data.health()));
                    // Set adult status BEFORE age to prevent automatic adult detection conflicts
                    storedCreature.setAdult(data.adult());
                    storedCreature.setMoCAge(data.age());

                    if (entity instanceof MoCEntityBigCat cat) {
                        cat.setHasAmulet(true);
                    }
                    if (formattedClass.equals("kitty") && entity instanceof MoCEntityKitty kitty) {
                        kitty.setKittyState(3);
                    }

                    UUID previousOwner = data.ownerId().orElse(null);
                    UUID newOwnerUUID = player.getUUID();
                    if (previousOwner == null) {
                        maybeRegisterPet(storedCreature, player);
                    } else if (!previousOwner.equals(newOwnerUUID)) {
                        transferOwnership(storedCreature, player, previousOwner);
                    }

                    if (level.addFreshEntity(entity)) {
                        MoCMessageHandler.sendToNear(entity, 64.0D, new MoCMessageAppear(entity.getId()));

                        if (previousOwner == null || data.name().isEmpty()) {
                            MoCTools.tameWithName(player, storedCreature);
                        }

                        player.setItemInHand(hand, emptyAmulet);
                        player.getCooldowns().addCooldown(emptyAmulet.getItem(), 10);

                        if (MoCreatures.instance.mapData != null) {
                            MoCPetData petData = MoCreatures.instance.mapData.getPetData(storedCreature.getOwnerId());
                            if (petData != null) {
                                petData.setInAmulet(storedCreature.getOwnerPetId(), false);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                if (MoCreatures.proxy.debug) {
                    MoCreatures.LOGGER.warn("Error spawning creature from amulet: ", e);
                }
            }
        }

        return InteractionResultHolder.success(stack);
    }

    private void maybeRegisterPet(IMoCTameable creature, Player player) {
        if (MoCreatures.instance.mapData == null) return;

        MoCPetData data = MoCreatures.instance.mapData.getPetData(player.getUUID());
        int max = MoCreatures.proxy.maxTamed;
        if (MoCTools.isThisPlayerAnOP(player)) max = MoCreatures.proxy.maxOPTamed;

        if (data == null) {
            if (max > 0 || !MoCreatures.proxy.enableOwnership) {
                MoCreatures.instance.mapData.updateOwnerPet(creature);
            }
        } else if (data.getTamedList().size() < max || !MoCreatures.proxy.enableOwnership) {
            MoCreatures.instance.mapData.updateOwnerPet(creature);
        }
    }

    private void transferOwnership(IMoCTameable creature, Player player, UUID oldOwner) {
        if (MoCreatures.instance.mapData == null) return;

        UUID newOwner = player.getUUID();
        MoCPetData newData = MoCreatures.instance.mapData.getPetData(newOwner);
        int max = MoCreatures.proxy.maxTamed;
        if (MoCTools.isThisPlayerAnOP(player)) max = MoCreatures.proxy.maxOPTamed;

        if ((newData != null && newData.getTamedList().size() < max) || (newData == null && max > 0) || !MoCreatures.proxy.enableOwnership) {
            MoCreatures.instance.mapData.updateOwnerPet(creature);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        PetAmuletData data = stack.get(MoCDataComponents.PET_AMULET.get());
        if (data == null) {
            return;
        }
        if (!data.spawnClass().isEmpty()) {
            tooltip.add(Component.literal(data.spawnClass()).withStyle(ChatFormatting.AQUA));
        }
        if (!data.name().isEmpty()) {
            tooltip.add(Component.literal(data.name()).withStyle(ChatFormatting.BLUE));
        }
        if (!data.ownerName().isEmpty()) {
            tooltip.add(Component.literal("Owned by " + data.ownerName()).withStyle(ChatFormatting.DARK_BLUE));
        }
    }
}
