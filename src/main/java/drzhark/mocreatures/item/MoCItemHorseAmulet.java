/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.hunter.MoCEntityBigCat;
import drzhark.mocreatures.entity.neutral.MoCEntityWyvern;
import drzhark.mocreatures.entity.tameable.MoCEntityTameableAnimal;
import drzhark.mocreatures.entity.tameable.MoCPetData;
import drzhark.mocreatures.init.MoCDataComponents;
import drzhark.mocreatures.init.MoCDataComponents.PetAmuletData;
import drzhark.mocreatures.init.MoCEntities;
import drzhark.mocreatures.init.MoCItems;
import drzhark.mocreatures.init.MoCSoundEvents;
import drzhark.mocreatures.network.MoCMessageHandler;
import drzhark.mocreatures.network.message.MoCMessageAppear;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Stateless Horse/Wyvern/Ghost Amulet backed by immutable {@link MoCDataComponents#PET_AMULET}.
 */
public class MoCItemHorseAmulet extends MoCItem {

    public MoCItemHorseAmulet(Item.Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        final ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.pass(stack);
        }

        PetAmuletData data = stack.get(MoCDataComponents.PET_AMULET.get());
        if (data == null || data.spawnClass().isEmpty()) {
            return InteractionResultHolder.pass(stack);
        }

        double dist = 3D;
        double newPosY = player.getY();
        double newPosX = player.getX() - (dist * Math.cos((MoCTools.realAngle(player.getYRot() - 90F)) / 57.29578F));
        double newPosZ = player.getZ() - (dist * Math.sin((MoCTools.realAngle(player.getYRot() - 90F)) / 57.29578F));

        if (!level.isClientSide) {
            try {
                String spawnClass = data.spawnClass().replace(MoCConstants.MOD_PREFIX, "").toLowerCase();
                MoCEntityTameableAnimal storedCreature = null;
                boolean isGhost = data.ghost();

                if (spawnClass.equalsIgnoreCase("wyvern")) {
                    storedCreature = MoCEntities.WYVERN.get().create(level);
                    if (storedCreature instanceof MoCEntityWyvern wyvern) {
                        wyvern.setIsGhost(true);
                        isGhost = true;
                    }
                } else if (spawnClass.equalsIgnoreCase("wildhorse") || spawnClass.equalsIgnoreCase("mochorse")) {
                    storedCreature = MoCEntities.WILDHORSE.get().create(level);
                } else {
                    ResourceLocation res = ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, spawnClass);
                    Entity created = BuiltInRegistries.ENTITY_TYPE.get(res).create(level);
                    if (created instanceof MoCEntityTameableAnimal tameable) {
                        storedCreature = tameable;
                        if (storedCreature instanceof MoCEntityBigCat bigCat) {
                            isGhost = true;
                            bigCat.setIsGhost(true);
                        }
                    }
                }

                if (storedCreature == null) {
                    return InteractionResultHolder.fail(stack);
                }

                storedCreature.setPos(newPosX, newPosY, newPosZ);
                storedCreature.setTypeMoC(data.creatureType());
                storedCreature.setTamed(true);
                storedCreature.setRideable(data.rideable());
                storedCreature.setPetName(data.name());
                storedCreature.setHealth(Math.max(1.0F, data.health()));
                // Set adult status BEFORE age to prevent automatic adult detection conflicts
                storedCreature.setAdult(data.adult());
                storedCreature.setMoCAge(data.age());
                storedCreature.setArmorType(data.armor());
                storedCreature.setOwnerPetId(data.petId());
                storedCreature.setOwnerId(player.getUUID());

                if (level.addFreshEntity(storedCreature)) {
                    MoCMessageHandler.sendToNear(storedCreature, 64.0D, new MoCMessageAppear(storedCreature.getId()));
                    MoCTools.playCustomSound(storedCreature, MoCSoundEvents.ENTITY_GENERIC_MAGIC_APPEAR.get());

                    ItemStack replacement = switch (data.creatureType()) {
                        case 21, 22 -> new ItemStack(MoCItems.AMULET_GHOST.get());
                        case 26, 27, 28 -> new ItemStack(MoCItems.AMULET_BONE.get());
                        case 39, 40 -> new ItemStack(MoCItems.AMULET_PEGASUS.get());
                        default -> (data.creatureType() > 47 && data.creatureType() < 60)
                                ? new ItemStack(MoCItems.AMULET_FAIRY.get())
                                : ItemStack.EMPTY;
                    };

                    if (isGhost || storedCreature.getIsGhost()) {
                        replacement = new ItemStack(MoCItems.AMULET_GHOST.get());
                    }

                    if (!replacement.isEmpty()) {
                        player.setItemInHand(hand, replacement);
                        player.getCooldowns().addCooldown(replacement.getItem(), 10);
                    }

                    if (MoCreatures.instance.mapData != null) {
                        MoCPetData petData = MoCreatures.instance.mapData.getPetData(storedCreature.getOwnerId());
                        if (petData != null) {
                            petData.setInAmulet(storedCreature.getOwnerPetId(), false);
                        }
                    }
                }
            } catch (Exception ex) {
                MoCreatures.LOGGER.warn("Unable to release entity '{}' from horse amulet", data.spawnClass(), ex);
            }
        }

        return InteractionResultHolder.success(stack);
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