/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.registry;

import drzhark.mocreatures.MoCConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public class MoCPOI {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, MoCConstants.MOD_ID);

    public static final ResourceKey<PoiType> WYVERN_PORTAL_KEY = ResourceKey.create(
            Registries.POINT_OF_INTEREST_TYPE,
            ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "wyvern_portal"));

    public static final DeferredHolder<PoiType, PoiType> WYVERN_PORTAL = POI_TYPES.register("wyvern_portal",
            () -> new PoiType(
                    Set.of(Blocks.QUARTZ_BLOCK.defaultBlockState()),
                    1,
                    1
            ));
}