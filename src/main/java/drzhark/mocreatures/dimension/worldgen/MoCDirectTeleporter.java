/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.dimension.worldgen;

import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.registry.MoCPOI;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

/**
 * Helper for creating safe 1.21.1 DimensionTransitions to/from the Wyvern Lair.
 */
public final class MoCDirectTeleporter {

    private MoCDirectTeleporter() {
    }

    public static DimensionTransition createTransition(ServerLevel destWorld, Entity entity, BlockPos pos, boolean generateStructure) {
        if (generateStructure) {
            BlockState block = destWorld.getBlockState(pos);
            if (!block.is(Blocks.QUARTZ_BLOCK)) {
                MoCWorldGenPortal portalGen = new MoCWorldGenPortal(
                        Blocks.QUARTZ_PILLAR.defaultBlockState(),
                        Blocks.QUARTZ_STAIRS.defaultBlockState(),
                        Blocks.QUARTZ_BLOCK.defaultBlockState(),
                        Blocks.QUARTZ_BLOCK.defaultBlockState()
                );
                portalGen.generate(destWorld, destWorld.getRandom(), pos);
                registerPortalPOI(destWorld, pos);
                ensureSafeLanding(destWorld, pos);
            }
        }

        Vec3 target = new Vec3(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D);
        return new DimensionTransition(
                destWorld,
                target,
                Vec3.ZERO,
                entity.getYRot(),
                entity.getXRot(),
                DimensionTransition.PLACE_PORTAL_TICKET.then(moved -> {
                    moved.fallDistance = 0.0F;
                    moved.setDeltaMovement(Vec3.ZERO);
                })
        );
    }

    private static void ensureSafeLanding(ServerLevel world, BlockPos pos) {
        for (int y = 1; y <= 5; y++) {
            BlockPos checkPos = pos.below(y);
            if (!world.getBlockState(checkPos).isAir()) {
                return;
            }
        }

        MoCreatures.LOGGER.debug("[MoC Portal] Creating safety platform at {}", pos);
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                BlockPos platformPos = pos.offset(dx, -1, dz);
                world.setBlock(platformPos, Blocks.QUARTZ_BLOCK.defaultBlockState(), 3);
            }
        }
    }

    private static void registerPortalPOI(ServerLevel world, BlockPos pos) {
        PoiManager poiManager = world.getPoiManager();
        poiManager.ensureLoadedAndValid(world, pos, 8);
        poiManager.add(pos, MoCPOI.WYVERN_PORTAL);
        MoCreatures.LOGGER.debug("[MoC Portal] Registered wyvern portal POI at {}", pos);
    }
}