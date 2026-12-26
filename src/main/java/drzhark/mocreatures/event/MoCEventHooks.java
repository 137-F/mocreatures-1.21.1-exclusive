/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.event;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.MoCEntityData;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import drzhark.mocreatures.entity.tameable.MoCPetMapData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.LevelEvent;

import java.util.Arrays;
import java.util.List;

public class MoCEventHooks {

    @SubscribeEvent
    public void onWorldUnload(LevelEvent.Unload event) {
        // Reset worldInitDone on both server and client when overworld unloads
        if (event.getLevel() instanceof ServerLevel serverLevel && serverLevel.dimension().equals(Level.OVERWORLD)) {
            MoCreatures.proxy.worldInitDone = false;
        }
    }

    @SubscribeEvent
    public void onWorldLoad(LevelEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) return;
        if (!serverLevel.dimension().equals(Level.OVERWORLD)) return;

        if (!MoCreatures.proxy.worldInitDone) {
            MoCPetMapData data = serverLevel.getDataStorage().computeIfAbsent(
                    MoCPetMapData.FACTORY,
                    MoCConstants.MOD_ID);
            MoCreatures.instance.mapData = data;
            MoCreatures.proxy.worldInitDone = true;
        }
    }

    @SubscribeEvent
    public void onLivingSpawnEvent(FinalizeSpawnEvent event) {
        LivingEntity entity = event.getEntity();
        // Fixed upstream bug: entityMap is keyed by EntityType<?>, not Class<?>
        MoCEntityData data = MoCreatures.entityMap.get(entity.getType());
        if (data == null) return; // not a MoC entity

        Level level = entity.level();
        List<ResourceKey<Level>> dimensionIDs = Arrays.asList(data.getDimensions());

        // Check if we're in the Wyvern dimension
        if (MoCTools.isInWyvernLair(entity)) {
            if (!MoCTools.canSpawnInWyvernLair(entity)) {
                event.setSpawnCancelled(true);
            }
            return;
        }

        if (!dimensionIDs.contains(level.dimension())) {
            event.setSpawnCancelled(true);
        } else if (data.getFrequency() <= 0) {
            event.setSpawnCancelled(true);
        }
    }

    @SubscribeEvent
    public void onLivingDeathEvent(LivingDeathEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            if (event.getEntity() instanceof IMoCTameable mocEntity) {
                if (mocEntity.getIsTamed() && mocEntity.getPetHealth() > 0 && !mocEntity.isRiderDisconnecting()) {
                    return;
                }

                if (mocEntity.getOwnerPetId() != -1 && MoCreatures.instance.mapData != null) {
                    MoCreatures.instance.mapData.removeOwnerPet(mocEntity, mocEntity.getOwnerPetId());
                }
            }
        }
    }

    @SubscribeEvent
    public void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        Player player = event.getEntity();
        if (player.getVehicle() instanceof IMoCTameable mocEntity) {
            mocEntity.setRiderDisconnecting(true);
        }
    }
}
