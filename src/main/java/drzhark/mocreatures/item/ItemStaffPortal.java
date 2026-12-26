/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.dimension.worldgen.MoCDirectTeleporter;
import drzhark.mocreatures.init.MoCDataComponents;
import drzhark.mocreatures.init.MoCDataComponents.PortalDestination;
import drzhark.mocreatures.registry.MoCPOI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * Stateless Wyvern Lair Portal Staff backed by {@link MoCDataComponents#PORTAL_DESTINATION}.
 */
public class ItemStaffPortal extends MoCItem {

    public static final ResourceKey<Level> WYVERN_DIM =
            ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("mocreatures", "wyvernlairworld"));

    public ItemStaffPortal(Item.Properties properties) {
        super(properties.stacksTo(1).durability(3));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.FAIL;
        }
        ItemStack stack = player.getItemInHand(context.getHand());

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.FAIL;
        }
        ServerLevel level = (ServerLevel) context.getLevel();

        // Disallow if mounted
        if (player.getVehicle() != null || !player.getPassengers().isEmpty()) {
            return InteractionResult.FAIL;
        }

        // Disallow Mending or Unbreaking
        HolderLookup.RegistryLookup<Enchantment> enchantmentsLookup =
                level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        boolean hasMending = enchantmentsLookup.get(Enchantments.MENDING)
                .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, stack) > 0)
                .orElse(false);
        boolean hasUnbreaking = enchantmentsLookup.get(Enchantments.UNBREAKING)
                .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, stack) > 0)
                .orElse(false);

        if (hasMending || hasUnbreaking) {
            String enchantments = hasMending && hasUnbreaking ? "mending, unbreaking"
                    : hasMending ? "mending" : "unbreaking";
            player.sendSystemMessage(Component.literal(MoCreatures.MOC_LOGO + " §cDetected illegal enchantment(s) '§a" + enchantments + "§c' on Staff Portal!\nThe item has been removed from your inventory."));
            player.getInventory().removeItem(stack);
            return InteractionResult.SUCCESS;
        }

        if (!level.dimension().equals(WYVERN_DIM)) {
            // Save return portal info immutably onto the ItemStack
            BlockPos returnPos = BlockPos.containing(player.getX(), player.getY(), player.getZ());
            stack.set(MoCDataComponents.PORTAL_DESTINATION.get(), new PortalDestination(returnPos, level.dimension()));

            // Teleport to Wyvern Lair
            ServerLevel wyvernWorld = serverPlayer.server.getLevel(WYVERN_DIM);
            if (wyvernWorld != null) {
                BlockPos targetPos = findDestinationPortal(wyvernWorld);
                wyvernWorld.getChunkSource().addRegionTicket(
                        TicketType.PORTAL, new ChunkPos(targetPos), 1, targetPos);
                DimensionTransition transition = MoCDirectTeleporter.createTransition(wyvernWorld, serverPlayer, targetPos, true);
                serverPlayer.changeDimension(transition);
                stack.hurtAndBreak(1, serverPlayer, LivingEntity.getSlotForHand(context.getHand()));
            }
        } else {
            // Return to original location
            PortalDestination destination = stack.get(MoCDataComponents.PORTAL_DESTINATION.get());
            ResourceKey<Level> returnDim = destination != null ? destination.dimension() : Level.OVERWORLD;
            ServerLevel returnWorld = serverPlayer.server.getLevel(returnDim);

            if (returnWorld != null) {
                BlockPos returnPos = destination != null
                        ? destination.pos().above()
                        : returnWorld.getSharedSpawnPos().above();
                returnWorld.getChunkSource().addRegionTicket(
                        TicketType.PORTAL, new ChunkPos(returnPos), 1, returnPos);
                DimensionTransition transition = MoCDirectTeleporter.createTransition(returnWorld, serverPlayer, returnPos, false);
                serverPlayer.changeDimension(transition);
                stack.hurtAndBreak(1, serverPlayer, LivingEntity.getSlotForHand(context.getHand()));
            } else {
                return InteractionResult.FAIL;
            }
        }

        return InteractionResult.SUCCESS;
    }

    private BlockPos findDestinationPortal(ServerLevel world) {
        PoiManager poiManager = world.getPoiManager();
        Optional<BlockPos> existingPortal = findExistingPortal(poiManager, world);
        if (existingPortal.isPresent()) {
            return existingPortal.get();
        }
        BlockPos spawnPos = world.getSharedSpawnPos();
        return findSuitableIslandLocation(world, spawnPos);
    }

    private Optional<BlockPos> findExistingPortal(PoiManager poiManager, ServerLevel world) {
        Predicate<Holder<PoiType>> poiPredicate = holder -> holder.is(MoCPOI.WYVERN_PORTAL_KEY);
        BlockPos centerPos = world.getSharedSpawnPos();

        try {
            Stream<PoiRecord> records = poiManager.getInRange(
                    poiPredicate,
                    centerPos,
                    500,
                    PoiManager.Occupancy.ANY);
            return records.findFirst().map(PoiRecord::getPos);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private BlockPos findSuitableIslandLocation(ServerLevel world, BlockPos startPos) {
        int searchRadius = 16;
        int maxSearchRadius = 128;

        while (searchRadius <= maxSearchRadius) {
            for (int x = startPos.getX() - searchRadius; x <= startPos.getX() + searchRadius; x += 8) {
                for (int z = startPos.getZ() - searchRadius; z <= startPos.getZ() + searchRadius; z += 8) {
                    if (Math.abs(x - startPos.getX()) == searchRadius || Math.abs(z - startPos.getZ()) == searchRadius) {
                        BlockPos candidatePos = findSafePortalPosition(world, new BlockPos(x, 0, z));
                        if (candidatePos != null) {
                            return candidatePos;
                        }
                    }
                }
            }
            searchRadius += 16;
        }

        return createSafePlatform(world, startPos);
    }

    private BlockPos findSafePortalPosition(ServerLevel world, BlockPos basePos) {
        int worldHeight = world.getMaxBuildHeight();
        int minHeight = world.getMinBuildHeight() + 10;

        for (int y = Math.min(worldHeight - 10, 100); y >= minHeight; y--) {
            BlockPos testPos = new BlockPos(basePos.getX(), y, basePos.getZ());
            if (isValidPortalSite(world, testPos)) {
                return testPos;
            }
        }
        return null;
    }

    private boolean isValidPortalSite(ServerLevel world, BlockPos pos) {
        for (int dy = 0; dy < 4; dy++) {
            BlockPos checkPos = pos.above(dy);
            if (!world.getBlockState(checkPos).isAir() && !world.getBlockState(checkPos).canBeReplaced()) {
                return false;
            }
        }

        BlockPos groundPos = pos.below();
        if (world.getBlockState(groundPos).isAir()) {
            boolean foundSolid = false;
            for (int dy = 1; dy <= 5; dy++) {
                BlockPos checkPos = pos.below(dy);
                if (!world.getBlockState(checkPos).isAir()) {
                    foundSolid = true;
                    break;
                }
            }
            if (!foundSolid) {
                return false;
            }
        }

        int solidCount = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos checkPos = pos.below().offset(dx, 0, dz);
                if (!world.getBlockState(checkPos).isAir()) {
                    solidCount++;
                }
            }
        }

        return solidCount >= 3;
    }

    private BlockPos createSafePlatform(ServerLevel world, BlockPos basePos) {
        int terrainHeight = world.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, basePos.getX(), basePos.getZ());
        int platformHeight = Math.max(terrainHeight + 5, 70);
        return new BlockPos(basePos.getX(), platformHeight, basePos.getZ());
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BLOCK;
    }

    @Override
    public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    @Override
    public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
        return false;
    }
}
