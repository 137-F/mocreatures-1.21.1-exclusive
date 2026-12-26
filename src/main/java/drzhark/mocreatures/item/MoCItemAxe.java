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
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class MoCItemAxe extends AxeItem {

    private final int specialWeaponType;

    public MoCItemAxe(Item.Properties properties, Tier material, float damage, float speed) {
        this(properties, material, damage, speed, 0);
    }

    public MoCItemAxe(Item.Properties properties, Tier material, float damage, float speed, int damageType) {
        super(material, properties.attributes(AxeItem.createAttributes(material, damage - 1.0F, speed - 4.0F)));
        this.specialWeaponType = damageType;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (MoCreatures.proxy.weaponEffects) {
            int timer = 15; // seconds
            switch (this.specialWeaponType) {
                case 1 -> target.addEffect(new MobEffectInstance(MobEffects.POISON, timer * 20, 1));
                case 2 -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, timer * 20, 0));
                case 3 -> target.igniteForSeconds(timer);
                case 4 -> target.addEffect(new MobEffectInstance(
                        target instanceof Player ? MobEffects.CONFUSION : MobEffects.WEAKNESS, timer * 20, 0));
                case 5 -> target.addEffect(new MobEffectInstance(
                        target instanceof Player ? MobEffects.BLINDNESS : MobEffects.WITHER, timer * 20, 0));
                default -> {
                }
            }
        }

        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if (MoCreatures.proxy.weaponEffects) {
            String key = switch (this.specialWeaponType) {
                case 1 -> "info.mocreatures.stingaxe1";
                case 2 -> "info.mocreatures.stingaxe2";
                case 3 -> "info.mocreatures.stingaxe3";
                case 4 -> "info.mocreatures.stingaxe4";
                case 5 -> "info.mocreatures.stingaxe5";
                default -> null;
            };
            if (key != null) {
                tooltip.add(Component.translatable(key).withStyle(ChatFormatting.BLUE));
            }
        }
    }
}
