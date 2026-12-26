/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.entity.*;
import drzhark.mocreatures.entity.aquatic.*;
import drzhark.mocreatures.entity.hostile.*;
import drzhark.mocreatures.entity.hunter.*;
import drzhark.mocreatures.entity.item.MoCEntityEgg;
import drzhark.mocreatures.entity.item.MoCEntityKittyBed;
import drzhark.mocreatures.entity.item.MoCEntityLitterBox;
import drzhark.mocreatures.entity.item.MoCEntityThrowableRock;
import drzhark.mocreatures.entity.neutral.*;
import drzhark.mocreatures.entity.passive.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Registry for Mo' Creatures entities (Exclusive Edition)
 */
@EventBusSubscriber(modid = MoCConstants.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class MoCEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister
            .create(Registries.ENTITY_TYPE, MoCConstants.MOD_ID);

    private static final Map<DeferredHolder<EntityType<?>, ? extends EntityType<? extends LivingEntity>>, Supplier<AttributeSupplier.Builder>> ENTITY_ATTRIBUTES = new HashMap<>();

    private static <T extends LivingEntity> DeferredHolder<EntityType<?>, EntityType<T>> registerEntity(
            String name,
            EntityType.EntityFactory<T> factory,
            MobCategory category,
            float width,
            float height,
            Supplier<AttributeSupplier.Builder> attributes,
            int primaryColor,
            int secondaryColor) {
        return registerEntity(name, factory, category, width, height, attributes);
    }

    private static <T extends LivingEntity> DeferredHolder<EntityType<?>, EntityType<T>> registerEntity(
            String name,
            EntityType.EntityFactory<T> factory,
            MobCategory category,
            float width,
            float height,
            Supplier<AttributeSupplier.Builder> attributes) {

        DeferredHolder<EntityType<?>, EntityType<T>> entityType = ENTITY_TYPES.register(name.toLowerCase(),
                () -> EntityType.Builder.of(factory, category)
                        .sized(width, height)
                        .clientTrackingRange(80)
                        .updateInterval(3)
                        .build(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, name.toLowerCase()).toString()));

        ENTITY_ATTRIBUTES.put(entityType, attributes);
        return entityType;
    }

    // Animal entities (Exclusive Edition)
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityBlackBear>> BLACK_BEAR = registerEntity("blackbear",
            MoCEntityBlackBear::new, MobCategory.CREATURE, 0.85F, 1.175F, MoCEntityBlackBear::createAttributes, 986897, 8609347);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityCrocodile>> CROCODILE = registerEntity("crocodile",
            MoCEntityCrocodile::new, MobCategory.CREATURE, 0.9F, 0.5F, MoCEntityCrocodile::createAttributes, 2698525, 10720356);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityElephant>> ELEPHANT = registerEntity("elephant",
            MoCEntityElephant::new, MobCategory.CREATURE, 1.1F, 3F, MoCEntityElephant::createAttributes, 4274216, 9337176);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityEnt>> ENT = registerEntity("ent",
            MoCEntityEnt::new, MobCategory.CREATURE, 1.4F, 7F, MoCEntityEnt::createAttributes, 9794886, 5800509);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFilchLizard>> FILCH_LIZARD = registerEntity("filchlizard",
            MoCEntityFilchLizard::new, MobCategory.CREATURE, 0.6f, 0.5f, MoCEntityFilchLizard::createAttributes, 9930060, 5580310);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityGrizzlyBear>> GRIZZLY_BEAR = registerEntity("grizzlybear",
            MoCEntityGrizzlyBear::new, MobCategory.CREATURE, 1.125F, 1.57F, MoCEntityGrizzlyBear::createAttributes, 3547151, 11371099);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityKitty>> KITTY = registerEntity("kitty",
            MoCEntityKitty::new, MobCategory.CREATURE, 0.8F, 0.8F, MoCEntityKitty::createAttributes, 16707009, 14861419);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityKomodo>> KOMODO_DRAGON = registerEntity("komododragon",
            MoCEntityKomodo::new, MobCategory.CREATURE, 1.25F, 0.9F, MoCEntityKomodo::createAttributes, 8615512, 3025185);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLeoger>> LEOGER = registerEntity("leoger",
            MoCEntityLeoger::new, MobCategory.CREATURE, 1.3F, 1.3815F, MoCEntityLeoger::createAttributes, 13274957, 6638124);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLeopard>> LEOPARD = registerEntity("leopard",
            MoCEntityLeopard::new, MobCategory.CREATURE, 1.165F, 1.01F, MoCEntityLeopard::createAttributes, 13478009, 3682085);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLiard>> LIARD = registerEntity("liard",
            MoCEntityLiard::new, MobCategory.CREATURE, 1.175F, 1.065F, MoCEntityLiard::createAttributes, 11965543, 8215850);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLion>> LION = registerEntity("lion",
            MoCEntityLion::new, MobCategory.CREATURE, 1.25F, 1.275F, MoCEntityLion::createAttributes, 11503958, 2234383);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLiger>> LIGER = registerEntity("liger",
            MoCEntityLiger::new, MobCategory.CREATURE, 1.35F, 1.43525F, MoCEntityLiger::createAttributes, 13347170, 9068088);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLither>> LITHER = registerEntity("lither",
            MoCEntityLither::new, MobCategory.CREATURE, 1.175F, 1.17F, MoCEntityLither::createAttributes, 2234897, 7821878);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityManticorePet>> MANTICORE_PET = registerEntity("manticorepet",
            MoCEntityManticorePet::new, MobCategory.CREATURE, 1.4F, 1.3F, MoCEntityManticorePet::createAttributes);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityMole>> MOLE = registerEntity("mole",
            MoCEntityMole::new, MobCategory.CREATURE, 1F, 0.5F, MoCEntityMole::createAttributes, 263173, 10646113);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityMouse>> MOUSE = registerEntity("mouse",
            MoCEntityMouse::new, MobCategory.CREATURE, 0.45F, 0.3F, MoCEntityMouse::createAttributes, 7428164, 15510186);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityOstrich>> OSTRICH = registerEntity("ostrich",
            MoCEntityOstrich::new, MobCategory.CREATURE, 0.8F, 2.225F, MoCEntityOstrich::createAttributes, 12884106, 10646377);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityPanthard>> PANTHARD = registerEntity("panthard",
            MoCEntityPanthard::new, MobCategory.CREATURE, 1.14F, 1.063175F, MoCEntityPanthard::createAttributes, 591108, 9005068);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityPanther>> PANTHER = registerEntity("panther",
            MoCEntityPanther::new, MobCategory.CREATURE, 1.175F, 1.065F, MoCEntityPanther::createAttributes, 1709584, 16768078);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityPanthger>> PANTHGER = registerEntity("panthger",
            MoCEntityPanthger::new, MobCategory.CREATURE, 1.225F, 1.2225F, MoCEntityPanthger::createAttributes, 2826517, 14348086);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityPetScorpion>> PET_SCORPION = registerEntity("petscorpion",
            MoCEntityPetScorpion::new, MobCategory.CREATURE, 1.4F, 0.9F, MoCEntityPetScorpion::createAttributes);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntitySnake>> SNAKE = registerEntity("snake",
            MoCEntitySnake::new, MobCategory.CREATURE, 1.4F, 0.5F, MoCEntitySnake::createAttributes, 670976, 11309312);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityTiger>> TIGER = registerEntity("tiger",
            MoCEntityTiger::new, MobCategory.CREATURE, 1.25F, 1.275F, MoCEntityTiger::createAttributes, 12476160, 2956299);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityTurtle>> TURTLE = registerEntity("turtle",
            MoCEntityTurtle::new, MobCategory.CREATURE, 0.6F, 0.425F, MoCEntityTurtle::createAttributes, 6505237, 10524955);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityHorse>> WILDHORSE = registerEntity("wildhorse",
            MoCEntityHorse::new, MobCategory.CREATURE, 1.3964844F, 1.6F, MoCEntityHorse::createAttributes, 9204829, 11379712);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityWyvern>> WYVERN = registerEntity("wyvern",
            MoCEntityWyvern::new, MobCategory.CREATURE, 1.45F, 1.55F, MoCEntityWyvern::registerAttributes, 11440923, 15526339);

    // Monster entities
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityCaveOgre>> CAVE_OGRE = registerEntity("caveogre",
            MoCEntityCaveOgre::new, MobCategory.MONSTER, 1.8F, 3.05F, MoCEntityCaveOgre::createAttributes, 5079480, 12581631);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFireOgre>> FIRE_OGRE = registerEntity("fireogre",
            MoCEntityFireOgre::new, MobCategory.MONSTER, 1.8F, 3.05F, MoCEntityFireOgre::createAttributes, 9440256, 14336256);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFlameWraith>> FLAME_WRAITH = registerEntity("flamewraith",
            MoCEntityFlameWraith::new, MobCategory.MONSTER, 0.6F, 1.3F, MoCEntityFlameWraith::createAttributes, 16777216, 16744064);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityGolem>> BIG_GOLEM = registerEntity("biggolem",
            MoCEntityGolem::new, MobCategory.MONSTER, 1.8F, 4.3F, MoCEntityGolem::createAttributes, 4868682, 52411);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityGreenOgre>> GREEN_OGRE = registerEntity("greenogre",
            MoCEntityGreenOgre::new, MobCategory.MONSTER, 1.8F, 3.05F, MoCEntityGreenOgre::createAttributes, 3355443, 6553856);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityHorseMob>> HORSE_MOB = registerEntity("horsemob",
            MoCEntityHorseMob::new, MobCategory.MONSTER, 1.3964844F, 1.6F, MoCEntityHorseMob::createAttributes, 2763306, 10579012);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityHellRat>> HELL_RAT = registerEntity("hellrat",
            MoCEntityHellRat::new, MobCategory.MONSTER, 0.7F, 0.65F, MoCEntityHellRat::createAttributes, 5064201, 10354944);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityManticore>> MANTICORE = registerEntity("manticore",
            MoCEntityManticore::new, MobCategory.MONSTER, 1.4F, 1.3F, MoCEntityManticore::createAttributes, 7954176, 3355443);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityDarkManticore>> DARK_MANTICORE = registerEntity("darkmanticore",
            MoCEntityDarkManticore::new, MobCategory.MONSTER, 1.35F, 1.45F, MoCEntityDarkManticore::createAttributes, 3289650, 657930);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFireManticore>> FIRE_MANTICORE = registerEntity("firemanticore",
            MoCEntityFireManticore::new, MobCategory.MONSTER, 1.35F, 1.45F, MoCEntityFireManticore::createAttributes, 7148552, 2819585);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFrostManticore>> FROST_MANTICORE = registerEntity("frostmanticore",
            MoCEntityFrostManticore::new, MobCategory.MONSTER, 1.35F, 1.45F, MoCEntityFrostManticore::createAttributes, 3559006, 2041389);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityPlainManticore>> PLAIN_MANTICORE = registerEntity("plainmanticore",
            MoCEntityPlainManticore::new, MobCategory.MONSTER, 1.35F, 1.45F, MoCEntityPlainManticore::createAttributes, 7623465, 5510656);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityToxicManticore>> TOXIC_MANTICORE = registerEntity("toxicmanticore",
            MoCEntityToxicManticore::new, MobCategory.MONSTER, 1.35F, 1.45F, MoCEntityToxicManticore::createAttributes, 6252034, 3365689);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityMiniGolem>> MINI_GOLEM = registerEntity("minigolem",
            MoCEntityMiniGolem::new, MobCategory.MONSTER, 0.6F, 1.3F, MoCEntityMiniGolem::createAttributes, 4734789, 12763842);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityOgre>> OGRE = registerEntity("ogre",
            MoCEntityOgre::new, MobCategory.MONSTER, 1.8F, 3.05F, MoCEntityOgre::createAttributes, 9204851, 6513507);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityRat>> RAT = registerEntity("rat",
            MoCEntityRat::new, MobCategory.MONSTER, 0.58F, 0.455F, MoCEntityRat::createAttributes, 3685435, 15838633);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityCaveScorpion>> CAVE_SCORPION = registerEntity("cavescorpion",
            MoCEntityCaveScorpion::new, MobCategory.MONSTER, 1.4F, 0.9F, MoCEntityCaveScorpion::createAttributes, 3289650, 855309);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityDirtScorpion>> DIRT_SCORPION = registerEntity("dirtscorpion",
            MoCEntityDirtScorpion::new, MobCategory.MONSTER, 1.4F, 0.9F, MoCEntityDirtScorpion::createAttributes, 6838816, 855309);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFireScorpion>> FIRE_SCORPION = registerEntity("firescorpion",
            MoCEntityFireScorpion::new, MobCategory.MONSTER, 1.4F, 0.9F, MoCEntityFireScorpion::createAttributes, 16711680, 855309);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityFrostScorpion>> FROST_SCORPION = registerEntity("frostscorpion",
            MoCEntityFrostScorpion::new, MobCategory.MONSTER, 1.4F, 0.9F, MoCEntityFrostScorpion::createAttributes, 12632256, 855309);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityUndeadScorpion>> UNDEAD_SCORPION = registerEntity("undeadscorpion",
            MoCEntityUndeadScorpion::new, MobCategory.MONSTER, 1.4F, 0.9F, MoCEntityUndeadScorpion::createAttributes, 1710618, 855309);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntitySilverSkeleton>> SILVER_SKELETON = registerEntity("silverskeleton",
            MoCEntitySilverSkeleton::new, MobCategory.MONSTER, 0.6F, 1.95F, MoCEntitySilverSkeleton::createAttributes, 13882323, 15658734);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityWerewolf>> WEREWOLF = registerEntity("werewolf",
            MoCEntityWerewolf::new, MobCategory.MONSTER, 0.6F, 1.8F, MoCEntityWerewolf::createAttributes, 7631459, 14408667);
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityWraith>> WRAITH = registerEntity("wraith",
            MoCEntityWraith::new, MobCategory.MONSTER, 0.6F, 1.3F, MoCEntityWraith::createAttributes, 2764582, 11579568);

    // Aquatic entities (Exclusive Edition: tameable/rideable Dolphin only)
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityDolphin>> DOLPHIN = registerEntity("dolphin",
            MoCEntityDolphin::new, MobCategory.WATER_CREATURE, 1.3F, 0.605F, MoCEntityAquatic::createAttributes, 4086148, 11251396);

    // Misc entities
    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityEgg>> EGG = ENTITY_TYPES.register("egg",
            () -> EntityType.Builder.<MoCEntityEgg>of(MoCEntityEgg::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .build(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "egg").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityKittyBed>> KITTY_BED = ENTITY_TYPES.register("kittybed",
            () -> EntityType.Builder.<MoCEntityKittyBed>of(MoCEntityKittyBed::new, MobCategory.MISC)
                    .sized(1.0F, 0.15F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .build(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "kittybed").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityLitterBox>> LITTERBOX = ENTITY_TYPES.register("litterbox",
            () -> EntityType.Builder.<MoCEntityLitterBox>of(MoCEntityLitterBox::new, MobCategory.MISC)
                    .sized(1.0F, 0.15F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .build(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "litterbox").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<MoCEntityThrowableRock>> TROCK = ENTITY_TYPES.register("trock",
            () -> EntityType.Builder.<MoCEntityThrowableRock>of(MoCEntityThrowableRock::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .build(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "trock").toString()));

    static {
        ENTITY_ATTRIBUTES.put(EGG, MoCEntityEgg::createAttributes);
        ENTITY_ATTRIBUTES.put(KITTY_BED, MoCEntityKittyBed::createAttributes);
        ENTITY_ATTRIBUTES.put(LITTERBOX, MoCEntityLitterBox::createAttributes);
    }

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        ENTITY_ATTRIBUTES.forEach((entityType, attributeSupplier) -> {
            try {
                AttributeSupplier attributes = attributeSupplier.get().build();
                event.put(entityType.get(), attributes);
            } catch (Exception e) {
                MoCreatures.LOGGER.error("Error registering attributes for entity: {}", entityType.getId(), e);
            }
        });
        MoCreatures.LOGGER.info("Registered entity attributes for {} entities", ENTITY_ATTRIBUTES.size());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        var op = RegisterSpawnPlacementsEvent.Operation.REPLACE;

        // Bears
        event.register(BLACK_BEAR.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(GRIZZLY_BEAR.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);

        // Ostrich & Herbivores
        event.register(OSTRICH.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(ELEPHANT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(WILDHORSE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);

        // Big Cats & Hybrids
        event.register(LEOPARD.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(LION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(PANTHER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(TIGER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(LEOGER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(LIARD.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(LIGER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(LITHER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(PANTHARD.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(PANTHGER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);

        // Other Animals
        event.register(CROCODILE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(ENT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(FILCH_LIZARD.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(KOMODO_DRAGON.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(MOLE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(MOUSE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(SNAKE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(TURTLE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(KITTY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityAnimal::checkAnimalSpawnRules, op);
        event.register(WYVERN.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) ->
                        spawnType == MobSpawnType.SPAWN_EGG || MoCEntityWyvern.getCanSpawnHere(entityType, world, spawnType, pos, random), op);

        // Monsters
        event.register(CAVE_OGRE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) -> spawnType == MobSpawnType.SPAWN_EGG
                        || MoCEntityMob.checkMobSpawnRules(entityType, world, spawnType, pos, random), op);
        event.register(FIRE_OGRE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(GREEN_OGRE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(BIG_GOLEM.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) -> spawnType == MobSpawnType.SPAWN_EGG
                        || MoCEntityMob.checkMobSpawnRules(entityType, world, spawnType, pos, random), op);
        event.register(MINI_GOLEM.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(HORSE_MOB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(HELL_RAT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(RAT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(DARK_MANTICORE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) -> spawnType == MobSpawnType.SPAWN_EGG
                        || MoCEntityMob.checkMobSpawnRules(entityType, world, spawnType, pos, random), op);
        event.register(FIRE_MANTICORE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(FROST_MANTICORE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(PLAIN_MANTICORE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(TOXIC_MANTICORE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(CAVE_SCORPION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) -> spawnType == MobSpawnType.SPAWN_EGG
                        || MoCEntityMob.checkMobSpawnRules(entityType, world, spawnType, pos, random), op);
        event.register(DIRT_SCORPION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(FIRE_SCORPION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(FROST_SCORPION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(UNDEAD_SCORPION.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(SILVER_SKELETON.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(FLAME_WRAITH.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(WRAITH.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MoCEntityMob::checkMobSpawnRules, op);
        event.register(WEREWOLF.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, spawnType, pos, random) -> spawnType == MobSpawnType.SPAWN_EGG
                        || MoCEntityMob.checkMobSpawnRules(entityType, world, spawnType, pos, random), op);

        // Aquatic
        event.register(DOLPHIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                MoCEntityAquatic::checkSurfaceWaterAnimalSpawnRules, op);
    }
}
