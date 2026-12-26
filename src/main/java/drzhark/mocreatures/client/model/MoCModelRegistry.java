/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.client.model;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.MoCreatures;
import drzhark.mocreatures.client.model.legacy.MoCLegacyModelBigCat1;
import drzhark.mocreatures.client.model.legacy.MoCLegacyModelBigCat2;
import drzhark.mocreatures.client.model.legacy.MoCLegacyModelScorpion;
import drzhark.mocreatures.init.MoCEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/**
 * Registers all model layers for MoCreatures entities
 */
@EventBusSubscriber(modid = MoCConstants.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class MoCModelRegistry {

    // Model layer locations for kept Exclusive Edition entities
    public static final ModelLayerLocation TURTLE = createModelLayer("turtle");
    public static final ModelLayerLocation MOUSE = createModelLayer("mouse");
    public static final ModelLayerLocation SNAKE = createModelLayer("snake");
    public static final ModelLayerLocation HORSE = createModelLayer("horse");
    public static final ModelLayerLocation HORSE_MOB = createModelLayer("horse_mob");
    public static final ModelLayerLocation BEAR = createModelLayer("bear");
    public static final ModelLayerLocation WRAITH = createModelLayer("wraith");
    public static final ModelLayerLocation WEREHUMAN = createModelLayer("werehuman");
    public static final ModelLayerLocation WEREWOLF = createModelLayer("werewolf");
    public static final ModelLayerLocation FILCH_LIZARD = createModelLayer("filch_lizard");
    public static final ModelLayerLocation DOLPHIN = createModelLayer("dolphin");
    public static final ModelLayerLocation EGG = createModelLayer("egg");
    public static final ModelLayerLocation KITTY = createModelLayer("kitty");
    public static final ModelLayerLocation KITTY_BED = createModelLayer("kitty_bed");
    public static final ModelLayerLocation KITTY_BED2 = createModelLayer("kitty_bed2");
    public static final ModelLayerLocation LITTER_BOX = createModelLayer("litter_box");
    public static final ModelLayerLocation RAT = createModelLayer("rat");
    public static final ModelLayerLocation SCORPION = createModelLayer("scorpion");
    public static final ModelLayerLocation PET_SCORPION = createModelLayer("pet_scorpion");
    public static final ModelLayerLocation CROCODILE = createModelLayer("crocodile");
    public static final ModelLayerLocation OSTRICH = createModelLayer("ostrich");
    public static final ModelLayerLocation BIG_GOLEM = createModelLayer("big_golem");
    public static final ModelLayerLocation ELEPHANT = createModelLayer("elephant");
    public static final ModelLayerLocation KOMODO = createModelLayer("komodo");
    public static final ModelLayerLocation WYVERN = createModelLayer("wyvern");
    public static final ModelLayerLocation OGRE = createModelLayer("ogre");
    public static final ModelLayerLocation MINI_GOLEM = createModelLayer("mini_golem");
    public static final ModelLayerLocation SILVER_SKELETON = createModelLayer("silver_skeleton");
    public static final ModelLayerLocation ENT = createModelLayer("ent");
    public static final ModelLayerLocation MOLE = createModelLayer("mole");
    public static final ModelLayerLocation MANTICORE = createModelLayer("manticore");
    public static final ModelLayerLocation MANTICORE_PET = createModelLayer("manticore_pet");
    public static final ModelLayerLocation BIG_CAT = createModelLayer("big_cat");
    
    // Legacy model layers
    public static final ModelLayerLocation LEGACY_BIG_CAT1 = createModelLayer("legacy_big_cat1");
    public static final ModelLayerLocation LEGACY_BIG_CAT2 = createModelLayer("legacy_big_cat2");
    public static final ModelLayerLocation LEGACY_SCORPION = createModelLayer("legacy_scorpion");

    /**
     * Create a model layer location with the MoCreatures namespace
     */
    @SuppressWarnings("removal")
    private static ModelLayerLocation createModelLayer(String name) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, name), "main");
    }

    /**
     * Register all layer definitions
     */
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(TURTLE, MoCModelTurtle::createBodyLayer);
        event.registerLayerDefinition(MOUSE, MoCModelMouse::createBodyLayer);
        event.registerLayerDefinition(SNAKE, MoCModelSnake::createBodyLayer);
        event.registerLayerDefinition(HORSE, MoCModelHorse::createBodyLayer);
        event.registerLayerDefinition(HORSE_MOB, MoCModelHorseMob::createBodyLayer);
        event.registerLayerDefinition(BEAR, MoCModelBear::createBodyLayer);
        event.registerLayerDefinition(WRAITH, MoCModelWraith::createBodyLayer);
        event.registerLayerDefinition(WEREHUMAN, MoCModelWerehuman::createBodyLayer);
        event.registerLayerDefinition(WEREWOLF, MoCModelWerewolf::createBodyLayer);
        event.registerLayerDefinition(FILCH_LIZARD, MoCModelFilchLizard::createBodyLayer);
        event.registerLayerDefinition(DOLPHIN, MoCModelDolphin::createBodyLayer);
        event.registerLayerDefinition(EGG, MoCModelEgg::createBodyLayer);
        event.registerLayerDefinition(KITTY, MoCModelKitty::createBodyLayer);
        event.registerLayerDefinition(KITTY_BED, MoCModelKittyBed::createBodyLayer);
        event.registerLayerDefinition(KITTY_BED2, MoCModelKittyBed2::createBodyLayer);
        event.registerLayerDefinition(LITTER_BOX, MoCModelLitterBox::createBodyLayer);
        event.registerLayerDefinition(RAT, MoCModelRat::createBodyLayer);
        event.registerLayerDefinition(SCORPION, MoCModelScorpion::createBodyLayer);
        event.registerLayerDefinition(PET_SCORPION, MoCModelPetScorpion::createBodyLayer);
        event.registerLayerDefinition(CROCODILE, MoCModelCrocodile::createBodyLayer);
        event.registerLayerDefinition(OSTRICH, MoCModelOstrich::createBodyLayer);
        event.registerLayerDefinition(BIG_GOLEM, MoCModelGolem::createBodyLayer);
        event.registerLayerDefinition(ELEPHANT, MoCModelElephant::createBodyLayer);
        event.registerLayerDefinition(KOMODO, MoCModelKomodo::createBodyLayer);
        event.registerLayerDefinition(WYVERN, MoCModelWyvern::createBodyLayer);
        event.registerLayerDefinition(OGRE, MoCModelOgre::createBodyLayer);
        event.registerLayerDefinition(MINI_GOLEM, MoCModelMiniGolem::createBodyLayer);
        event.registerLayerDefinition(SILVER_SKELETON, MoCModelSilverSkeleton::createBodyLayer);
        event.registerLayerDefinition(ENT, MoCModelEnt::createBodyLayer);
        event.registerLayerDefinition(MOLE, MoCModelMole::createBodyLayer);
        event.registerLayerDefinition(MANTICORE, MoCModelManticore::createBodyLayer);
        event.registerLayerDefinition(MANTICORE_PET, MoCModelManticorePet::createBodyLayer);
        event.registerLayerDefinition(BIG_CAT, MoCModelBigCat::createBodyLayer);
        
        // Legacy models
        event.registerLayerDefinition(LEGACY_BIG_CAT1, MoCLegacyModelBigCat1::createBodyLayer);
        event.registerLayerDefinition(LEGACY_BIG_CAT2, MoCLegacyModelBigCat2::createBodyLayer);
        event.registerLayerDefinition(LEGACY_SCORPION, MoCLegacyModelScorpion::createBodyLayer);
    }
}