/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.event;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.init.MoCEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/**
 * Event handler specifically for managing the Wyvern dimension mob spawning
 */
@EventBusSubscriber(modid = MoCConstants.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class MoCWyvernDimensionHandler {

    private static final Supplier<List<EntityType<?>>> ALLOWED_ENTITIES_SUPPLIER = () -> Arrays.asList(
            MoCEntities.WYVERN.get(),
            MoCEntities.SNAKE.get(),
            MoCEntities.FILCH_LIZARD.get()
    );

    private static List<EntityType<?>> getAllowedEntities() {
        return ALLOWED_ENTITIES_SUPPLIER.get();
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onCheckSpawn(MobSpawnEvent.PositionCheck event) {
        Mob entity = event.getEntity();

        if (entity.level() != null &&
                entity.level().dimension().location().toString().equals("mocreatures:wyvernlairworld")) {

            if (MoCreatures.proxy.debug) {
                MoCreatures.LOGGER.info("MoCWyvernDimensionHandler: Checking spawn for {} in Wyvern dimension",
                        entity.getType().getDescriptionId());
            }

            if (getAllowedEntities().contains(entity.getType())) {
                if (MoCreatures.proxy.debug) {
                    MoCreatures.LOGGER.info("MoCWyvernDimensionHandler: Allowing {} to spawn in Wyvern dimension",
                            entity.getType().getDescriptionId());
                }
                event.setResult(MobSpawnEvent.PositionCheck.Result.SUCCEED);
            }
        }
    }
}