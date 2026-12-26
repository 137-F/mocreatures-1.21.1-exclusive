/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCreatures;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class MoCItemSword extends SwordItem {

    private final int specialWeaponType;

    public MoCItemSword(Item.Properties properties, Tier material) {
        this(properties, material, 0);
    }

    public MoCItemSword(Item.Properties properties, Tier material, int damageType) {
        super(material, properties.attributes(SwordItem.createAttributes(material, 3, -2.4F)));
        this.specialWeaponType = damageType;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (MoCreatures.proxy.weaponEffects) {
            int timer = 10 * 20; // duration in ticks

            switch (this.specialWeaponType) {
                case 1 -> target.addEffect(new MobEffectInstance(MobEffects.POISON, timer, 1));
                case 2 -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, timer, 0));
                case 3 -> target.igniteForSeconds(10);
                case 4 -> target.addEffect(new MobEffectInstance(
                        target instanceof Player ? MobEffects.CONFUSION : MobEffects.WEAKNESS, timer, 0));
                case 5 -> target.addEffect(new MobEffectInstance(
                        target instanceof Player ? MobEffects.BLINDNESS : MobEffects.WITHER, timer, 0));
                default -> {
                }
            }
        }

        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flagIn) {
        if (MoCreatures.proxy.weaponEffects) {
            String translationKey = switch (this.specialWeaponType) {
                case 1 -> "info.mocreatures.stingdefault1";
                case 2 -> "info.mocreatures.stingdefault2";
                case 3 -> "info.mocreatures.stingdefault3";
                case 4 -> "info.mocreatures.stingdefault4";
                case 5 -> "info.mocreatures.stingdefault5";
                default -> null;
            };
            if (translationKey != null) {
                tooltip.add(Component.translatable(translationKey).withStyle(ChatFormatting.BLUE));
            }
        }
    }
}
