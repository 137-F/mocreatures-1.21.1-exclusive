/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.client;

import drzhark.mocreatures.client.gui.MoCGUIEntityNamer;
import drzhark.mocreatures.entity.IMoCEntity;
import drzhark.mocreatures.entity.hostile.MoCEntityGolem;
import drzhark.mocreatures.entity.hostile.MoCEntityOgre;
import drzhark.mocreatures.entity.passive.MoCEntityHorse;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

/**
 * Client-only hooks invoked from clientbound packets and client item interactions.
 * Kept isolated so dedicated servers never load client-only classes.
 */
public final class MoCClientHooks {

    private MoCClientHooks() {
    }

    public static net.minecraft.core.RegistryAccess getClientRegistryAccess() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level != null ? mc.level.registryAccess() : null;
    }

    public static void openHorseGuideBook(ItemStack bookStack) {
        BookViewScreen.BookAccess access = BookViewScreen.BookAccess.fromItem(bookStack);
        if (access != null) {
            Minecraft.getInstance().setScreen(new BookViewScreen(access));
        }
    }

    public static void handleAnimation(int entityId, int animationType) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity entity = mc.level.getEntity(entityId);
            if (entity instanceof IMoCEntity mocEntity) {
                mocEntity.performAnimation(animationType);
            }
        }
    }

    public static void handleAppear(int entityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity entity = mc.level.getEntity(entityId);
            if (entity instanceof MoCEntityHorse horse) {
                horse.MaterializeFX();
            }
        }
    }

    public static void handleAttachedEntity(int sourceEntityId, int targetEntityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity sourceEntity = mc.level.getEntity(sourceEntityId);
            Entity targetEntity = mc.level.getEntity(targetEntityId);
            if (sourceEntity != null && targetEntity != null) {
                sourceEntity.startRiding(targetEntity);
            }
        }
    }

    public static void handleExplode(int entityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity ent = mc.level.getEntity(entityId);
            if (ent instanceof MoCEntityOgre ogre) {
                ogre.performDestroyBlastAttack();
            }
        }
    }

    public static void handleHealth(int entityId, float health) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity entity = mc.level.getEntity(entityId);
            if (entity instanceof Mob mob) {
                mob.setHealth(health);
            }
        }
    }

    public static void handleHeart(int entityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity ent = mc.level.getEntity(entityId);
            if (ent instanceof IMoCTameable tameable) {
                tameable.spawnHeart();
            }
        }
    }

    public static void handleNameGui(int entityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            return;
        }
        Entity ent = mc.level.getEntity(entityId);
        if (ent instanceof IMoCEntity mocEntity) {
            mc.setScreen(new MoCGUIEntityNamer(mocEntity, mocEntity.getPetName()));
        }
    }

    public static void handleShuffle(int entityId, boolean flag) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity ent = mc.level.getEntity(entityId);
            if (ent instanceof MoCEntityHorse horse && !flag) {
                horse.shuffleCounter = 0;
            }
        }
    }

    public static void handleTwoBytes(int entityId, byte slot, byte value) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity ent = mc.level.getEntity(entityId);
            if (ent instanceof MoCEntityGolem golem) {
                golem.saveGolemCube(slot, value);
            }
        }
    }

    public static void handleVanish(int entityId) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity ent = mc.level.getEntity(entityId);
            if (ent instanceof MoCEntityHorse horse) {
                horse.setVanishC((byte) 1);
            }
        }
    }
}
