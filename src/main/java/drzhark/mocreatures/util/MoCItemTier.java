/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.util;

import com.google.common.base.Suppliers;
import drzhark.mocreatures.init.MoCItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public enum MoCItemTier implements Tier {

    SILVER(BlockTags.INCORRECT_FOR_IRON_TOOL, 304, 9.5F, 3.0F, 19, () -> Ingredient.of(MoCItems.ANCIENTSILVERINGOT.get())),
    SCORPC(BlockTags.INCORRECT_FOR_IRON_TOOL, 371, 7.5F, 2.5F, 16, () -> Ingredient.of(MoCItems.CHITINCAVE.get())),
    SCORPF(BlockTags.INCORRECT_FOR_IRON_TOOL, 371, 7.5F, 2.5F, 16, () -> Ingredient.of(MoCItems.CHITINFROST.get())),
    SCORPN(BlockTags.INCORRECT_FOR_IRON_TOOL, 371, 7.5F, 2.5F, 16, () -> Ingredient.of(MoCItems.CHITINNETHER.get())),
    SCORPD(BlockTags.INCORRECT_FOR_IRON_TOOL, 371, 7.5F, 2.5F, 16, () -> Ingredient.of(MoCItems.CHITIN.get())),
    SCORPU(BlockTags.INCORRECT_FOR_IRON_TOOL, 371, 7.5F, 2.5F, 16, () -> Ingredient.of(MoCItems.CHITINUNDEAD.get())),
    STING(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 8, 6.0F, 0.0F, 5, () -> Ingredient.EMPTY);

    private final TagKey<Block> incorrectBlocksForDrops;
    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    MoCItemTier(TagKey<Block> incorrectBlocksForDrops, int uses, float speed, float damage, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.incorrectBlocksForDrops = incorrectBlocksForDrops;
        this.uses = uses;
        this.speed = speed;
        this.damage = damage;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = Suppliers.memoize(repairIngredient::get);
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return damage;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return incorrectBlocksForDrops;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }
}
