/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.item.*;
import drzhark.mocreatures.util.MoCArmorMaterial;
import drzhark.mocreatures.util.MoCItemTier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MoCItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MoCConstants.MOD_ID);

    // Misc
    public static final DeferredHolder<Item, Item> HORSE_GUIDE = ITEMS.register("horseguide", () -> new ItemHorseGuide(new Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> RECORD_SHUFFLE = ITEMS.register("recordshuffle", () -> new MoCItemRecord(MoCItemRecord.SHUFFLING_SONG, new Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> HORSE_SADDLE = ITEMS.register("horsesaddle", () -> new MoCItemHorseSaddle(new Properties()));
    public static final DeferredHolder<Item, Item> HAYSTACK = ITEMS.register("haystack", () -> new MoCItem(new Properties().stacksTo(16)));

    public static final DeferredHolder<Item, Item> SUGAR_LUMP = ITEMS.register("sugarlump", () -> new MoCItemFood.Builder(new Properties(), 1, 0.1F, false, 12)
            .setPotionEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0), 0.15F)
            .setPotionEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 80, 0), 1.0F).build());

    public static final DeferredHolder<Item, Item> MOC_EGG = ITEMS.register("mocegg", () -> new MoCItemEgg(new Properties()));
    public static final DeferredHolder<Item, Item> BIGCAT_CLAW = ITEMS.register("bigcatclaw", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> WHIP = ITEMS.register("whip", () -> new MoCItemWhip(new Properties()));
    public static final DeferredHolder<Item, Item> STAFF_PORTAL = ITEMS.register("staffportal", () -> new ItemStaffPortal(new Properties()));
    public static final DeferredHolder<Item, Item> MEDALLION = ITEMS.register("medallion", () -> new MoCItem(new Properties()));
    @SuppressWarnings("unchecked")
    public static final DeferredHolder<Item, Item>[] KITTYBED = new DeferredHolder[16];
    static {
        for (int i = 0; i < 16; i++) {
            DyeColor dye = DyeColor.byId(i);
            String colorName = dye.getName();
            int finalI = i;
            KITTYBED[i] = ITEMS.register("kittybed_" + colorName, () -> new MoCItemKittyBed(new Item.Properties(), finalI));
        }
    }
    public static final DeferredHolder<Item, Item> LITTER_BOX = ITEMS.register("kittylitter", () -> new MoCItemLitterBox(new Properties()));
    public static final DeferredHolder<Item, Item> WOOL_BALL = ITEMS.register("woolball", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> PET_FOOD = ITEMS.register("petfood", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> REPTILE_HIDE = ITEMS.register("reptilehide", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> FUR = ITEMS.register("fur", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> ESSENCE_DARKNESS = ITEMS.register("essencedarkness", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> ESSENCE_FIRE = ITEMS.register("essencefire", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> ESSENCE_UNDEAD = ITEMS.register("essenceundead", () -> new MoCItem(new Properties()));
    public static final DeferredHolder<Item, Item> ESSENCE_LIGHT = ITEMS.register("essencelight", () -> new MoCItem(new Properties()));

    // Materials & Drops
    public static final DeferredHolder<Item, Item> HEARTDARKNESS = ITEMS.register("heartdarkness", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> HEARTFIRE = ITEMS.register("heartfire", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> HEARTUNDEAD = ITEMS.register("heartundead", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> UNICORNHORN = ITEMS.register("unicornhorn", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> HORSEARMORCRYSTAL = ITEMS.register("horsearmorcrystal", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ANIMALHIDE = ITEMS.register("hide", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHITINCAVE = ITEMS.register("chitinblack", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHITINFROST = ITEMS.register("chitinfrost", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHITINNETHER = ITEMS.register("chitinnether", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHITINUNDEAD = ITEMS.register("chitinundead", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHITIN = ITEMS.register("chitin", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> TUSKSWOOD = ITEMS.register("tuskswood", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> TUSKSIRON = ITEMS.register("tusksiron", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> TUSKSDIAMOND = ITEMS.register("tusksdiamond", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ELEPHANTHARNESS = ITEMS.register("elephantharness", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ELEPHANTCHEST = ITEMS.register("elephantchest", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ELEPHANTGARMENT = ITEMS.register("elephantgarment", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ELEPHANTHOWDAH = ITEMS.register("elephanthowdah", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> MAMMOTHPLATFORM = ITEMS.register("mammothplatform", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SCROLLFREEDOM = ITEMS.register("scrolloffreedom", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SCROLLOFSALE = ITEMS.register("scrollofsale", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SCROLLOFOWNER = ITEMS.register("scrollofowner", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ANCIENTSILVERSCRAP = ITEMS.register("ancientsilverscrap", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ANCIENTSILVERINGOT = ITEMS.register("ancientsilveringot", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> ANCIENTSILVERNUGGET = ITEMS.register("ancientsilvernugget", () -> new MoCItem(new Item.Properties()));
    public static final DeferredHolder<Item, Item> FIRESTONECHUNK = ITEMS.register("firestonechunk", () -> new MoCItem(new Item.Properties()));

    // Amulets
    public static final DeferredHolder<Item, Item> AMULET_BONE = ITEMS.register("amuletbone", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_BONE_FULL = ITEMS.register("amuletbonefull", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_GHOST = ITEMS.register("amuletghost", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_GHOST_FULL = ITEMS.register("amuletghostfull", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_FAIRY = ITEMS.register("amuletfairy", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_FAIRY_FULL = ITEMS.register("amuletfairyfull", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_PEGASUS = ITEMS.register("amuletpegasus", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMULET_PEGASUS_FULL = ITEMS.register("amuletpegasusfull", () -> new MoCItemHorseAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> FISH_NET = ITEMS.register("fishnet", () -> new MoCItemPetAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> FISH_NET_FULL = ITEMS.register("fishnetfull", () -> new MoCItemPetAmulet(new Item.Properties()));
    public static final DeferredHolder<Item, Item> PET_AMULET = ITEMS.register("petamulet", () -> new MoCItemPetAmulet(new Item.Properties(), 1));
    public static final DeferredHolder<Item, Item> PET_AMULET_FULL = ITEMS.register("petamuletfull", () -> new MoCItemPetAmulet(new Item.Properties(), 1));

    // Food
    public static final DeferredHolder<Item, Item> MYSTIC_PEAR = ITEMS.register("mysticpear", () -> new MoCItemFood.Builder(new Item.Properties(), 4, 0.8F, false, 16).setAlwaysEdible().setPotionEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 10 * 20, 1), 1.0F).setPotionEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 10 * 20, 1), 1.0F).build());
    public static final DeferredHolder<Item, Item> OMELET = ITEMS.register("omelet", () -> new MoCItemFood.Builder(new Item.Properties(), 3, 0.5F, false).build());
    public static final DeferredHolder<Item, Item> OSTRICH_RAW = ITEMS.register("ostrichraw", () -> new MoCItemFood.Builder(new Item.Properties(), 3, 0.4F, true).setPotionEffect(new MobEffectInstance(MobEffects.HUNGER, 30 * 20, 0), 0.8F).build());
    public static final DeferredHolder<Item, Item> OSTRICH_COOKED = ITEMS.register("ostrichcooked", () -> new MoCItemFood.Builder(new Item.Properties(), 7, 0.8F, true).build());
    public static final DeferredHolder<Item, Item> RAT_BURGER = ITEMS.register("ratburger", () -> new MoCItemFood.Builder(new Item.Properties(), 9, 0.5F, false).build());
    public static final DeferredHolder<Item, Item> RAT_COOKED = ITEMS.register("ratcooked", () -> new MoCItemFood.Builder(new Item.Properties(), 4, 0.5F, true).build());
    public static final DeferredHolder<Item, Item> RAT_RAW = ITEMS.register("ratraw", () -> new MoCItemFood.Builder(new Item.Properties(), 2, 0.1F, true).setPotionEffect(new MobEffectInstance(MobEffects.HUNGER, 30 * 20, 0), 0.8F).build());
    public static final DeferredHolder<Item, Item> TURTLE_COOKED = ITEMS.register("turtlecooked", () -> new MoCItemFood.Builder(new Item.Properties(), 6, 0.7F, true).build());
    public static final DeferredHolder<Item, Item> TURTLE_RAW = ITEMS.register("turtleraw", () -> new MoCItemFood.Builder(new Item.Properties(), 2, 0.2F, true).build());
    public static final DeferredHolder<Item, Item> TURTLE_SOUP = ITEMS.register("turtlesoup", () -> new MoCItemTurtleSoup.Builder(new Item.Properties().stacksTo(1), 8, 0.8F, false).build());

    // Weapons
    public static final DeferredHolder<Item, Item> NUNCHAKU = ITEMS.register("nunchaku", () -> new MoCItemSword(new Item.Properties(), Tiers.IRON));
    public static final DeferredHolder<Item, Item> SAI = ITEMS.register("sai", () -> new MoCItemSword(new Item.Properties(), Tiers.IRON));
    public static final DeferredHolder<Item, Item> BO = ITEMS.register("bo", () -> new MoCItemSword(new Item.Properties(), Tiers.IRON));
    public static final DeferredHolder<Item, Item> KATANA = ITEMS.register("katana", () -> new MoCItemSword(new Item.Properties(), Tiers.IRON));
    public static final DeferredHolder<Item, Item> SILVERSWORD = ITEMS.register("silversword", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SILVER));
    public static final DeferredHolder<Item, Item> SILVERAXE = ITEMS.register("silveraxe", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SILVER, 10.0F, 1.1F));
    public static final DeferredHolder<Item, Item> SCORPSWORDCAVE = ITEMS.register("scorpswordcave", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SCORPC, 4));
    public static final DeferredHolder<Item, Item> SCORPAXECAVE = ITEMS.register("scorpaxecave", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SCORPC, 9.5F, 1.0F, 4));
    public static final DeferredHolder<Item, Item> SCORPSWORDFROST = ITEMS.register("scorpswordfrost", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SCORPF, 2));
    public static final DeferredHolder<Item, Item> SCORPAXEFROST = ITEMS.register("scorpaxefrost", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SCORPF, 9.5F, 1.0F, 2));
    public static final DeferredHolder<Item, Item> SCORPSWORDNETHER = ITEMS.register("scorpswordnether", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SCORPN, 3));
    public static final DeferredHolder<Item, Item> SCORPAXENETHER = ITEMS.register("scorpaxenether", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SCORPN, 9.5F, 1.0F, 3));
    public static final DeferredHolder<Item, Item> SCORPSWORDDIRT = ITEMS.register("scorpsworddirt", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SCORPD, 1));
    public static final DeferredHolder<Item, Item> SCORPAXEDIRT = ITEMS.register("scorpaxedirt", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SCORPD, 9.5F, 1.0F, 1));
    public static final DeferredHolder<Item, Item> SCORPSWORDUNDEAD = ITEMS.register("scorpswordundead", () -> new MoCItemSword(new Item.Properties(), MoCItemTier.SCORPU, 5));
    public static final DeferredHolder<Item, Item> SCORPAXEUNDEAD = ITEMS.register("scorpaxeundead", () -> new MoCItemAxe(new Item.Properties(), MoCItemTier.SCORPU, 9.5F, 1.0F, 5));
    public static final DeferredHolder<Item, Item> SCORPSTINGCAVE = ITEMS.register("scorpstingcave", () -> new MoCItemWeapon(new Item.Properties(), MoCItemTier.STING, 4));
    public static final DeferredHolder<Item, Item> SCORPSTINGFROST = ITEMS.register("scorpstingfrost", () -> new MoCItemWeapon(new Item.Properties(), MoCItemTier.STING, 2));
    public static final DeferredHolder<Item, Item> SCORPSTINGNETHER = ITEMS.register("scorpstingnether", () -> new MoCItemWeapon(new Item.Properties(), MoCItemTier.STING, 3));
    public static final DeferredHolder<Item, Item> SCORPSTINGDIRT = ITEMS.register("scorpstingdirt", () -> new MoCItemWeapon(new Item.Properties(), MoCItemTier.STING, 1));
    public static final DeferredHolder<Item, Item> SCORPSTINGUNDEAD = ITEMS.register("scorpstingundead", () -> new MoCItemWeapon(new Item.Properties(), MoCItemTier.STING, 5));

    // Armor
    public static final DeferredHolder<Item, Item> PLATE_CROC = ITEMS.register("reptileplate", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.CROC, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.CROC_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_CROC = ITEMS.register("reptilehelmet", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.CROC, ArmorItem.Type.HELMET, MoCArmorMaterial.CROC_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_CROC = ITEMS.register("reptilelegs", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.CROC, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.CROC_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_CROC = ITEMS.register("reptileboots", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.CROC, ArmorItem.Type.BOOTS, MoCArmorMaterial.CROC_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SCORP_D = ITEMS.register("scorphelmetdirt", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPD, ArmorItem.Type.HELMET, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> PLATE_SCORP_D = ITEMS.register("scorpplatedirt", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPD, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SCORP_D = ITEMS.register("scorplegsdirt", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPD, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SCORP_D = ITEMS.register("scorpbootsdirt", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPD, ArmorItem.Type.BOOTS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SCORP_F = ITEMS.register("scorphelmetfrost", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPF, ArmorItem.Type.HELMET, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> PLATE_SCORP_F = ITEMS.register("scorpplatefrost", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPF, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SCORP_F = ITEMS.register("scorplegsfrost", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPF, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SCORP_F = ITEMS.register("scorpbootsfrost", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPF, ArmorItem.Type.BOOTS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SCORP_N = ITEMS.register("scorphelmetnether", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPN, ArmorItem.Type.HELMET, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> PLATE_SCORP_N = ITEMS.register("scorpplatenether", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPN, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SCORP_N = ITEMS.register("scorplegsnether", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPN, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SCORP_N = ITEMS.register("scorpbootsnether", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPN, ArmorItem.Type.BOOTS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SCORP_C = ITEMS.register("scorphelmetcave", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPC, ArmorItem.Type.HELMET, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> PLATE_SCORP_C = ITEMS.register("scorpplatecave", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPC, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SCORP_C = ITEMS.register("scorplegscave", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPC, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SCORP_C = ITEMS.register("scorpbootscave", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPC, ArmorItem.Type.BOOTS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SCORP_U = ITEMS.register("scorphelmetundead", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPU, ArmorItem.Type.HELMET, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> PLATE_SCORP_U = ITEMS.register("scorpplateundead", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPU, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SCORP_U = ITEMS.register("scorplegsundead", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPU, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SCORP_U = ITEMS.register("scorpbootsundead", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SCORPU, ArmorItem.Type.BOOTS, MoCArmorMaterial.SCORP_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_FUR = ITEMS.register("furhelmet", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.FUR, ArmorItem.Type.HELMET, MoCArmorMaterial.FUR_DURABILITY));
    public static final DeferredHolder<Item, Item> CHEST_FUR = ITEMS.register("furchest", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.FUR, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.FUR_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_FUR = ITEMS.register("furlegs", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.FUR, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.FUR_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_FUR = ITEMS.register("furboots", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.FUR, ArmorItem.Type.BOOTS, MoCArmorMaterial.FUR_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_HIDE = ITEMS.register("hidehelmet", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.HIDE, ArmorItem.Type.HELMET, MoCArmorMaterial.HIDE_DURABILITY));
    public static final DeferredHolder<Item, Item> CHEST_HIDE = ITEMS.register("hidechest", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.HIDE, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.HIDE_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_HIDE = ITEMS.register("hidelegs", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.HIDE, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.HIDE_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_HIDE = ITEMS.register("hideboots", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.HIDE, ArmorItem.Type.BOOTS, MoCArmorMaterial.HIDE_DURABILITY));
    public static final DeferredHolder<Item, Item> HELMET_SILVER = ITEMS.register("ancient_silver_helmet", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SILVER, ArmorItem.Type.HELMET, MoCArmorMaterial.SILVER_DURABILITY));
    public static final DeferredHolder<Item, Item> CHEST_SILVER = ITEMS.register("ancient_silver_chestplate", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SILVER, ArmorItem.Type.CHESTPLATE, MoCArmorMaterial.SILVER_DURABILITY));
    public static final DeferredHolder<Item, Item> LEGS_SILVER = ITEMS.register("ancient_silver_leggings", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SILVER, ArmorItem.Type.LEGGINGS, MoCArmorMaterial.SILVER_DURABILITY));
    public static final DeferredHolder<Item, Item> BOOTS_SILVER = ITEMS.register("ancient_silver_boots", () -> new MoCItemArmor(new Item.Properties(), MoCArmorMaterial.SILVER, ArmorItem.Type.BOOTS, MoCArmorMaterial.SILVER_DURABILITY));
}