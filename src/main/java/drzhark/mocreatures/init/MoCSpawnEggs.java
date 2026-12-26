/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@EventBusSubscriber(modid = MoCConstants.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class MoCSpawnEggs {
    public static final DeferredRegister<Item> SPAWN_EGGS = DeferredRegister.create(Registries.ITEM, MoCConstants.MOD_ID);

    // Animal entities
    public static final DeferredHolder<Item, Item> BLACK_BEAR_SPAWN_EGG = registerSpawnEgg("blackbear",
            () -> MoCEntities.BLACK_BEAR.get(), 986897, 8609347);
    public static final DeferredHolder<Item, Item> CROCODILE_SPAWN_EGG = registerSpawnEgg("crocodile",
            () -> MoCEntities.CROCODILE.get(), 2698525, 10720356);
    public static final DeferredHolder<Item, Item> ELEPHANT_SPAWN_EGG = registerSpawnEgg("elephant",
            () -> MoCEntities.ELEPHANT.get(), 4274216, 9337176);
    public static final DeferredHolder<Item, Item> ENT_SPAWN_EGG = registerSpawnEgg("ent",
            () -> MoCEntities.ENT.get(), 9794886, 5800509);
    public static final DeferredHolder<Item, Item> FILCHLIZARD_SPAWN_EGG = registerSpawnEgg("filchlizard",
            () -> MoCEntities.FILCH_LIZARD.get(), 9930060, 5580310);
    public static final DeferredHolder<Item, Item> GRIZZLYBEAR_SPAWN_EGG = registerSpawnEgg("grizzlybear",
            () -> MoCEntities.GRIZZLY_BEAR.get(), 3547151, 11371099);
    public static final DeferredHolder<Item, Item> KITTY_SPAWN_EGG = registerSpawnEgg("kitty",
            () -> MoCEntities.KITTY.get(), 16707009, 14861419);
    public static final DeferredHolder<Item, Item> KOMODODRAGON_SPAWN_EGG = registerSpawnEgg("komododragon",
            () -> MoCEntities.KOMODO_DRAGON.get(), 8615512, 3025185);
    public static final DeferredHolder<Item, Item> LEOGER_SPAWN_EGG = registerSpawnEgg("leoger",
            () -> MoCEntities.LEOGER.get(), 13274957, 6638124);
    public static final DeferredHolder<Item, Item> LEOPARD_SPAWN_EGG = registerSpawnEgg("leopard",
            () -> MoCEntities.LEOPARD.get(), 13478009, 3682085);
    public static final DeferredHolder<Item, Item> LIARD_SPAWN_EGG = registerSpawnEgg("liard",
            () -> MoCEntities.LIARD.get(), 11965543, 8215850);
    public static final DeferredHolder<Item, Item> LION_SPAWN_EGG = registerSpawnEgg("lion",
            () -> MoCEntities.LION.get(), 11503958, 2234383);
    public static final DeferredHolder<Item, Item> LIGER_SPAWN_EGG = registerSpawnEgg("liger",
            () -> MoCEntities.LIGER.get(), 13347170, 9068088);
    public static final DeferredHolder<Item, Item> LITHER_SPAWN_EGG = registerSpawnEgg("lither",
            () -> MoCEntities.LITHER.get(), 2234897, 7821878);
    public static final DeferredHolder<Item, Item> MOLE_SPAWN_EGG = registerSpawnEgg("mole",
            () -> MoCEntities.MOLE.get(), 263173, 10646113);
    public static final DeferredHolder<Item, Item> MOUSE_SPAWN_EGG = registerSpawnEgg("mouse",
            () -> MoCEntities.MOUSE.get(), 7428164, 15510186);
    public static final DeferredHolder<Item, Item> OSTRICH_SPAWN_EGG = registerSpawnEgg("ostrich",
            () -> MoCEntities.OSTRICH.get(), 12884106, 10646377);
    public static final DeferredHolder<Item, Item> PANTHARD_SPAWN_EGG = registerSpawnEgg("panthard",
            () -> MoCEntities.PANTHARD.get(), 591108, 9005068);
    public static final DeferredHolder<Item, Item> PANTHER_SPAWN_EGG = registerSpawnEgg("panther",
            () -> MoCEntities.PANTHER.get(), 1709584, 16768078);
    public static final DeferredHolder<Item, Item> PANTHGER_SPAWN_EGG = registerSpawnEgg("panthger",
            () -> MoCEntities.PANTHGER.get(), 2826517, 14348086);
    public static final DeferredHolder<Item, Item> SNAKE_SPAWN_EGG = registerSpawnEgg("snake",
            () -> MoCEntities.SNAKE.get(), 670976, 11309312);
    public static final DeferredHolder<Item, Item> TIGER_SPAWN_EGG = registerSpawnEgg("tiger",
            () -> MoCEntities.TIGER.get(), 12476160, 2956299);
    public static final DeferredHolder<Item, Item> TURTLE_SPAWN_EGG = registerSpawnEgg("turtle",
            () -> MoCEntities.TURTLE.get(), 6505237, 10524955);
    public static final DeferredHolder<Item, Item> WILDHORSE_SPAWN_EGG = registerSpawnEgg("wildhorse",
            () -> MoCEntities.WILDHORSE.get(), 9204829, 11379712);
    public static final DeferredHolder<Item, Item> WYVERN_SPAWN_EGG = registerSpawnEgg("wyvern",
            () -> MoCEntities.WYVERN.get(), 11440923, 15526339);

    // Monster entities
    public static final DeferredHolder<Item, Item> CAVEOGRE_SPAWN_EGG = registerSpawnEgg("caveogre",
            () -> MoCEntities.CAVE_OGRE.get(), 5079480, 12581631);
    public static final DeferredHolder<Item, Item> FIREOGRE_SPAWN_EGG = registerSpawnEgg("fireogre",
            () -> MoCEntities.FIRE_OGRE.get(), 9440256, 14336256);
    public static final DeferredHolder<Item, Item> FLAMEWRAITH_SPAWN_EGG = registerSpawnEgg("flamewraith",
            () -> MoCEntities.FLAME_WRAITH.get(), 16777216, 16744064);
    public static final DeferredHolder<Item, Item> BIGGOLEM_SPAWN_EGG = registerSpawnEgg("biggolem",
            () -> MoCEntities.BIG_GOLEM.get(), 4868682, 52411);
    public static final DeferredHolder<Item, Item> GREENOGRE_SPAWN_EGG = registerSpawnEgg("greenogre",
            () -> MoCEntities.GREEN_OGRE.get(), 3355443, 6553856);
    public static final DeferredHolder<Item, Item> HORSEMOB_SPAWN_EGG = registerSpawnEgg("horsemob",
            () -> MoCEntities.HORSE_MOB.get(), 2763306, 10579012);
    public static final DeferredHolder<Item, Item> HELLRAT_SPAWN_EGG = registerSpawnEgg("hellrat",
            () -> MoCEntities.HELL_RAT.get(), 5064201, 10354944);
    public static final DeferredHolder<Item, Item> DARKMANTICORE_SPAWN_EGG = registerSpawnEgg("darkmanticore",
            () -> MoCEntities.DARK_MANTICORE.get(), 3289650, 657930);
    public static final DeferredHolder<Item, Item> FIREMANTICORE_SPAWN_EGG = registerSpawnEgg("firemanticore",
            () -> MoCEntities.FIRE_MANTICORE.get(), 7148552, 2819585);
    public static final DeferredHolder<Item, Item> FROSTMANTICORE_SPAWN_EGG = registerSpawnEgg("frostmanticore",
            () -> MoCEntities.FROST_MANTICORE.get(), 3559006, 2041389);
    public static final DeferredHolder<Item, Item> PLAINMANTICORE_SPAWN_EGG = registerSpawnEgg("plainmanticore",
            () -> MoCEntities.PLAIN_MANTICORE.get(), 7623465, 5510656);
    public static final DeferredHolder<Item, Item> TOXICMANTICORE_SPAWN_EGG = registerSpawnEgg("toxicmanticore",
            () -> MoCEntities.TOXIC_MANTICORE.get(), 6252034, 3365689);
    public static final DeferredHolder<Item, Item> MINIGOLEM_SPAWN_EGG = registerSpawnEgg("minigolem",
            () -> MoCEntities.MINI_GOLEM.get(), 4734789, 12763842);
    public static final DeferredHolder<Item, Item> RAT_SPAWN_EGG = registerSpawnEgg("rat",
            () -> MoCEntities.RAT.get(), 3685435, 15838633);
    public static final DeferredHolder<Item, Item> CAVESCORPION_SPAWN_EGG = registerSpawnEgg("cavescorpion",
            () -> MoCEntities.CAVE_SCORPION.get(), 3289650, 855309);
    public static final DeferredHolder<Item, Item> DIRTSCORPION_SPAWN_EGG = registerSpawnEgg("dirtscorpion",
            () -> MoCEntities.DIRT_SCORPION.get(), 6838816, 855309);
    public static final DeferredHolder<Item, Item> FIRESCORPION_SPAWN_EGG = registerSpawnEgg("firescorpion",
            () -> MoCEntities.FIRE_SCORPION.get(), 16711680, 855309);
    public static final DeferredHolder<Item, Item> FROSTSCORPION_SPAWN_EGG = registerSpawnEgg("frostscorpion",
            () -> MoCEntities.FROST_SCORPION.get(), 12632256, 855309);
    public static final DeferredHolder<Item, Item> UNDEADSCORPION_SPAWN_EGG = registerSpawnEgg("undeadscorpion",
            () -> MoCEntities.UNDEAD_SCORPION.get(), 1710618, 855309);
    public static final DeferredHolder<Item, Item> SILVERSKELETON_SPAWN_EGG = registerSpawnEgg("silverskeleton",
            () -> MoCEntities.SILVER_SKELETON.get(), 13882323, 15658734);
    public static final DeferredHolder<Item, Item> WEREWOLF_SPAWN_EGG = registerSpawnEgg("werewolf",
            () -> MoCEntities.WEREWOLF.get(), 7631459, 14408667);
    public static final DeferredHolder<Item, Item> WRAITH_SPAWN_EGG = registerSpawnEgg("wraith",
            () -> MoCEntities.WRAITH.get(), 2764582, 11579568);

    // Aquatic entities
    public static final DeferredHolder<Item, Item> DOLPHIN_SPAWN_EGG = registerSpawnEgg("dolphin",
            () -> MoCEntities.DOLPHIN.get(), 4086148, 11251396);

    private static DeferredHolder<Item, Item> registerSpawnEgg(String entityName,
            Supplier<? extends EntityType<? extends Mob>> entityTypeSupplier, int primaryColor, int secondaryColor) {
        return SPAWN_EGGS.register(entityName + "_spawn_egg",
                () -> new DeferredSpawnEggItem(entityTypeSupplier, primaryColor, secondaryColor, new Item.Properties()));
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> MoCreatures.LOGGER.info("Setting up Mo'Creatures spawn eggs"));
    }
}