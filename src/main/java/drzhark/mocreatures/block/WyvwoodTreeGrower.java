/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.block;

import drzhark.mocreatures.MoCConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.Optional;

public final class WyvwoodTreeGrower {

    public static final ResourceKey<ConfiguredFeature<?, ?>> WYVWOOD_DARK_OAK =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "wyvwood_dark_oak"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> WYVWOOD_LARGE_DARK_OAK =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "wyvwood_large_dark_oak"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> WYVWOOD_SPRUCE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "wyvwood_spruce"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> WYVWOOD_LARGE_SPRUCE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "wyvwood_large_spruce"));

    public static final TreeGrower WYVWOOD = new TreeGrower(
            "mocreatures:wyvwood",
            0.5F,
            Optional.of(WYVWOOD_LARGE_DARK_OAK),
            Optional.of(WYVWOOD_LARGE_SPRUCE),
            Optional.of(WYVWOOD_DARK_OAK),
            Optional.of(WYVWOOD_SPRUCE),
            Optional.empty(),
            Optional.empty()
    );

    private WyvwoodTreeGrower() {
    }
}