/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public class MoCLootTables {
    private static ResourceKey<LootTable> table(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, path));
    }

    // Chests
    public static final ResourceKey<LootTable> WYVERN_NEST = table("chests/wyvern_nest");

    // Animals
    public static final ResourceKey<LootTable> CROCODILE = table("entities/crocodile");
    public static final ResourceKey<LootTable> KITTY = table("entities/kitty");
    public static final ResourceKey<LootTable> KOMODO_DRAGON = table("entities/komodo_dragon");
    public static final ResourceKey<LootTable> MOLE = table("entities/mole");
    public static final ResourceKey<LootTable> OSTRICH = table("entities/ostrich");
    public static final ResourceKey<LootTable> TURTLE = table("entities/turtle");
    // Bears
    public static final ResourceKey<LootTable> BLACK_BEAR = table("entities/black_bear");
    public static final ResourceKey<LootTable> GRIZZLY_BEAR = table("entities/grizzly_bear");
    // Big Cats
    public static final ResourceKey<LootTable> LEOGER = table("entities/leoger");
    public static final ResourceKey<LootTable> LEOPARD = table("entities/leopard");
    public static final ResourceKey<LootTable> LIARD = table("entities/liard");
    public static final ResourceKey<LootTable> LIGER = table("entities/liger");
    public static final ResourceKey<LootTable> LION = table("entities/lion");
    public static final ResourceKey<LootTable> LITHER = table("entities/lither");
    public static final ResourceKey<LootTable> PANTHARD = table("entities/panthard");
    public static final ResourceKey<LootTable> PANTHER = table("entities/panther");
    public static final ResourceKey<LootTable> PANTHGER = table("entities/panthger");
    public static final ResourceKey<LootTable> TIGER = table("entities/tiger");
    // Dragons
    public static final ResourceKey<LootTable> WYVERN = table("entities/wyvern");
    // Filch Lizard
    public static final ResourceKey<LootTable> FILCH_LIZARD = table("entities/filch_lizard/filch_lizard");
    public static final ResourceKey<LootTable> FILCH_LIZARD_SPAWN = table("entities/filch_lizard/filch_lizard_spawn");
    public static final ResourceKey<LootTable> FILCH_LIZARD_STEAL = table("entities/filch_lizard/filch_lizard_steal");
    // Golems
    public static final ResourceKey<LootTable> BIG_GOLEM = table("entities/big_golem");
    public static final ResourceKey<LootTable> MINI_GOLEM = table("entities/mini_golem");
    // Manticores
    public static final ResourceKey<LootTable> DARK_MANTICORE = table("entities/dark_manticore");
    public static final ResourceKey<LootTable> FIRE_MANTICORE = table("entities/fire_manticore");
    public static final ResourceKey<LootTable> FROST_MANTICORE = table("entities/frost_manticore");
    public static final ResourceKey<LootTable> PLAIN_MANTICORE = table("entities/plain_manticore");
    public static final ResourceKey<LootTable> TOXIC_MANTICORE = table("entities/toxic_manticore");
    // Ogres
    public static final ResourceKey<LootTable> CAVE_OGRE = table("entities/cave_ogre");
    public static final ResourceKey<LootTable> FIRE_OGRE = table("entities/fire_ogre");
    public static final ResourceKey<LootTable> GREEN_OGRE = table("entities/green_ogre");
    // Rodents
    public static final ResourceKey<LootTable> HELL_RAT = table("entities/hell_rat");
    public static final ResourceKey<LootTable> MOUSE = table("entities/mouse");
    public static final ResourceKey<LootTable> RAT = table("entities/rat");
    // Sea Creatures
    public static final ResourceKey<LootTable> DOLPHIN = table("entities/aquatic/dolphin");
    // Scorpions
    public static final ResourceKey<LootTable> CAVE_SCORPION = table("entities/cave_scorpion");
    public static final ResourceKey<LootTable> DIRT_SCORPION = table("entities/dirt_scorpion");
    public static final ResourceKey<LootTable> FIRE_SCORPION = table("entities/fire_scorpion");
    public static final ResourceKey<LootTable> FROST_SCORPION = table("entities/frost_scorpion");
    public static final ResourceKey<LootTable> UNDEAD_SCORPION = table("entities/undead_scorpion");
    // Undead
    public static final ResourceKey<LootTable> FLAME_WRAITH = table("entities/flame_wraith");
    public static final ResourceKey<LootTable> SILVER_SKELETON = table("entities/silver_skeleton");
    public static final ResourceKey<LootTable> WRAITH = table("entities/wraith");
    // Werewolves
    public static final ResourceKey<LootTable> WEREHUMAN = table("entities/werehuman");
    public static final ResourceKey<LootTable> WEREWOLF = table("entities/werewolf");
}
