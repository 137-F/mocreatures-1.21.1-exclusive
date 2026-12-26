/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.util;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.init.MoCItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class MoCArmorMaterial {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MoCConstants.MOD_ID);

    public static final int CROC_DURABILITY = 10;
    public static final int FUR_DURABILITY = 4;
    public static final int HIDE_DURABILITY = 8;
    public static final int SCORP_DURABILITY = 18;
    public static final int SILVER_DURABILITY = 15;

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CROC = register(
            "croc", baseStats(1, 3, 4, 1), 17, SoundEvents.ARMOR_EQUIP_LEATHER, 1.0F, 0.0F,
            () -> Ingredient.of(MoCItems.REPTILE_HIDE.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> FUR = register(
            "fur", baseStats(1, 2, 2, 1), 15, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(MoCItems.FUR.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> HIDE = register(
            "hide", baseStats(1, 3, 3, 1), 18, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(MoCItems.ANIMALHIDE.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCORPD = register(
            "scorpd", baseStats(2, 6, 7, 2), 16, SoundEvents.ARMOR_EQUIP_GOLD, 2.0F, 0.0F,
            () -> Ingredient.of(MoCItems.CHITIN.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCORPF = register(
            "scorpf", baseStats(2, 6, 7, 2), 16, SoundEvents.ARMOR_EQUIP_GOLD, 2.0F, 0.0F,
            () -> Ingredient.of(MoCItems.CHITINFROST.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCORPN = register(
            "scorpn", baseStats(2, 6, 7, 2), 16, SoundEvents.ARMOR_EQUIP_GOLD, 2.0F, 0.0F,
            () -> Ingredient.of(MoCItems.CHITINNETHER.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCORPC = register(
            "scorpc", baseStats(2, 6, 7, 2), 16, SoundEvents.ARMOR_EQUIP_GOLD, 2.0F, 0.0F,
            () -> Ingredient.of(MoCItems.CHITINCAVE.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCORPU = register(
            "scorpu", baseStats(2, 6, 7, 2), 16, SoundEvents.ARMOR_EQUIP_GOLD, 2.0F, 0.0F,
            () -> Ingredient.of(MoCItems.CHITINUNDEAD.get()));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SILVER = register(
            "silver", baseStats(2, 6, 5, 2), 22, SoundEvents.ARMOR_EQUIP_GOLD, 1.5F, 0.0F,
            () -> Ingredient.of(MoCItems.ANCIENTSILVERINGOT.get()));

    private MoCArmorMaterial() {
    }

    private static DeferredHolder<ArmorMaterial, ArmorMaterial> register(
            String name,
            Map<ArmorItem.Type, Integer> defense,
            int enchantmentValue,
            Holder<SoundEvent> equipSound,
            float toughness,
            float knockbackResistance,
            Supplier<Ingredient> repairIngredient) {
        ResourceLocation textureId = ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, name);
        return ARMOR_MATERIALS.register(name, () -> new ArmorMaterial(
                defense,
                enchantmentValue,
                equipSound,
                repairIngredient,
                List.of(new ArmorMaterial.Layer(textureId)),
                toughness,
                knockbackResistance
        ));
    }

    private static Map<ArmorItem.Type, Integer> baseStats(int boots, int leggings, int chestplate, int helmet) {
        return Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, boots);
            map.put(ArmorItem.Type.LEGGINGS, leggings);
            map.put(ArmorItem.Type.CHESTPLATE, chestplate);
            map.put(ArmorItem.Type.HELMET, helmet);
            map.put(ArmorItem.Type.BODY, chestplate);
        });
    }
}
