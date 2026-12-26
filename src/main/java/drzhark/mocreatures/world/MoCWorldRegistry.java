package drzhark.mocreatures.world;

import org.apache.commons.lang3.tuple.Pair;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.config.biome.BiomeConfig;
import drzhark.mocreatures.config.biome.BiomeSpawnConfig;
import drzhark.mocreatures.config.biome.MoCConfig;
import drzhark.mocreatures.config.biome.SpawnBiomeData;
import drzhark.mocreatures.entity.MoCEntityData;
import drzhark.mocreatures.init.MoCEntities;
import drzhark.mocreatures.world.MoCSpawnRegistryCache;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.common.world.ModifiableStructureInfo;

import java.util.Map;

public class MoCWorldRegistry {

    public static void modifyStructure(Holder<Structure> structure, ModifiableStructureInfo.StructureInfo.Builder builder) {
        if (structure.is(BuiltinStructures.VILLAGE_DESERT) || structure.is(BuiltinStructures.VILLAGE_PLAINS) || structure.is(BuiltinStructures.VILLAGE_SAVANNA) || structure.is(BuiltinStructures.VILLAGE_SNOWY) || structure.is(BuiltinStructures.VILLAGE_TAIGA)) {
            // Get kitty from cache to avoid chunk deadlocks
            EntityType<?> kitty = MoCSpawnRegistryCache.ENTITIES.get("kitty");
            if (kitty != null) {
                // Get kitty spawn data from entity map
                MoCEntityData kittyData = getEntityData(kitty);
                if (kittyData != null && kittyData.getCanSpawn() && kittyData.getFrequency() > 0) {
                    int spawnWeight = Math.max(1, kittyData.getFrequency() / 4); // Reduced weight for village spawns
                    builder.getStructureSettings().getOrAddSpawnOverrides(MobCategory.CREATURE)
                        .addSpawn(new MobSpawnSettings.SpawnerData(kitty, spawnWeight, 1, 3));
                }
            }
        }
    }

    /**
     * Helper method to get entity data from MoCreatures.entityMap
     */
    private static MoCEntityData getEntityData(EntityType<?> entityType) {
        if (MoCreatures.entityMap == null) {
            MoCreatures.LOGGER.warn("MoCWorldRegistry: entityMap is null! Spawn system not initialized.");
            return null;
        }
        return MoCreatures.entityMap.get(entityType);
    }



    private static ResourceLocation getBiomeName(Holder<Biome> biome) {
        return biome.unwrap().map((resourceKey) -> resourceKey.location(), (noKey) -> null);
    }

    public static boolean testBiome(Pair<String, SpawnBiomeData> entry, Holder<Biome> biome) {
        boolean result = false;
        try {
            result = BiomeConfig.test(entry, biome, getBiomeName(biome));
        } catch (Exception e) {
            MoCreatures.LOGGER.warn("could not test biome config for " + entry.getLeft() + ", defaulting to no spawns for mob");
            result = false;
        }
        return result;
    }

    public static void addBiomeSpawns(Holder<Biome> biome, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        // Early exit if cache is not initialized
        if (MoCSpawnRegistryCache.ENTITIES == null || MoCSpawnRegistryCache.ENTITIES.isEmpty()) {
            return;
        }
        
        ResourceLocation biomeRL = getBiomeName(biome);
        if (biomeRL == null) {
            return;
        }
        
        String biomeName = biomeRL.toString();
        int spawnsAdded = 0;
        
        // Debug: Check if this is a wyvern lair biome
        boolean isWyvernLair = biomeName.contains("wyvernlair");
        if (isWyvernLair && MoCreatures.proxy.debug) {
            MoCreatures.LOGGER.info("Processing Wyvern Lair biome: {}", biomeName);
        }
        
        // Limit the number of spawn attempts to prevent excessive processing
        int maxSpawnChecks = 150; // Increased to accommodate all entities in cache (123+ entities)
        int spawnChecks = 0;
        
        // Only process entities that are actually in the cache and have valid spawn data
        for (Map.Entry<String, EntityType<?>> entry : MoCSpawnRegistryCache.ENTITIES.entrySet()) {
            String creatureName = entry.getKey();
            EntityType<?> entityType = entry.getValue();
            
            if (entityType == null) continue;
            
            // Quick pre-check: only do expensive processing if entity has spawn data
            BiomeSpawnConfig.CreatureSpawnData spawnData = BiomeSpawnConfig.getSpawnData(creatureName);
            if (spawnData == null || !spawnData.enabled || spawnData.weight <= 0) {
                continue;
            }
            
            // Safety check to prevent infinite loops during world generation
            if (++spawnChecks > maxSpawnChecks) {
                MoCreatures.LOGGER.warn("Reached maximum spawn checks ({}) for biome {}, stopping to prevent server freeze", maxSpawnChecks, biomeName);
                break;
            }
            
            // Debug: Log for specific entities in wyvern lair
            boolean isWyvernEntity = creatureName.equals("snake") || 
                                   creatureName.equals("filch_lizard") || creatureName.equals("wyvern");
            
            if (isWyvernLair && isWyvernEntity && MoCreatures.proxy.debug) {
                MoCreatures.LOGGER.info("  Checking entity: {}", creatureName);
            }
            
            try {
                // Only test biome if we have valid spawn data (already checked above)
                if (!BiomeSpawnConfig.testBiome(creatureName, biome, biomeRL)) {
                    if (isWyvernLair && isWyvernEntity && MoCreatures.proxy.debug) {
                        MoCreatures.LOGGER.info("    Biome test failed for entity: {}", creatureName);
                    }
                    continue;
                }
                
                if (isWyvernLair && isWyvernEntity && MoCreatures.proxy.debug) {
                    MoCreatures.LOGGER.info("    SUCCESS: Adding {} to spawn list with weight {}, category {}", 
                        creatureName, spawnData.weight, spawnData.category);
                }
                
                // Convert category string to MobCategory
                MobCategory category;
                try {
                    category = MobCategory.valueOf(spawnData.category);
                } catch (IllegalArgumentException e) {
                    category = MobCategory.CREATURE; // Default without logging during world gen
                }
                
                // Add the spawn
                builder.getMobSpawnSettings().getSpawner(category).add(
                    new MobSpawnSettings.SpawnerData(entityType, (int) (spawnData.weight * MoCreatures.proxy.spawnMultiplier), spawnData.minCount, spawnData.maxCount)
                );
                
                spawnsAdded++;
                
            } catch (Exception e) {
                if (isWyvernLair && isWyvernEntity && MoCreatures.proxy.debug) {
                    MoCreatures.LOGGER.error("    Exception processing entity {}: {}", creatureName, e.getMessage());
                }
                MoCreatures.LOGGER.debug("Error processing entity {} for biome {}: {}", creatureName, biomeName, e.getMessage());
            }
        }
        
        if (isWyvernLair && MoCreatures.proxy.debug) {
            MoCreatures.LOGGER.info("Finished processing Wyvern Lair biome: {} - Added {} spawns total", biomeName, spawnsAdded);
        }
        
        // Early return if we're using the new system
        if (spawnsAdded > 0) {
            return;
        }
    }
}