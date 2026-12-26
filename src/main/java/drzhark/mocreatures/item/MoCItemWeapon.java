/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCreatures;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class MoCItemWeapon extends MoCItem {

    private final Tier material;
    private final int specialWeaponType;

    public MoCItemWeapon(Item.Properties properties, Tier material) {
        this(properties, material, 0);
    }

    public MoCItemWeapon(Item.Properties properties, Tier material, int damageType) {
        super(properties
                .stacksTo(1)
                .durability(material.getUses())
                .attributes(createWeaponAttributes(material)));
        this.material = material;
        this.specialWeaponType = damageType;
    }

    private static ItemAttributeModifiers createWeaponAttributes(Tier material) {
        return ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 3.0D + material.getAttackDamageBonus(), AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND
                )
                .build();
    }

    public float getAttackDamage() {
        return this.material.getAttackDamageBonus();
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return state.is(Blocks.COBWEB) ? 15.0F : 1.5F;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (MoCreatures.proxy.weaponEffects) {
            int timer = 10; // seconds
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
        return true;
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        final ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        return InteractionResultHolder.success(stack);
    }

    @Override
    public int getEnchantmentValue() {
        return this.material.getEnchantmentValue();
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level world, BlockState state, BlockPos pos, LivingEntity entity) {
        if (!world.isClientSide && state.getDestroySpeed(world, pos) != 0.0F) {
            stack.hurtAndBreak(1, entity, EquipmentSlot.MAINHAND);
        }
        return true;
    }

    public String getToolMaterialName() {
        return this.material.toString();
    }

    @Override
    public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
        return this.material.getRepairIngredient().test(repair) || super.isValidRepairItem(toRepair, repair);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if (MoCreatures.proxy.weaponEffects) {
            switch (this.specialWeaponType) {
                case 1 -> tooltip.add(Component.translatable("info.mocreatures.stingdefault1").withStyle(ChatFormatting.BLUE));
                case 2 -> tooltip.add(Component.translatable("info.mocreatures.stingdefault2").withStyle(ChatFormatting.BLUE));
                case 3 -> tooltip.add(Component.translatable("info.mocreatures.stingdefault3").withStyle(ChatFormatting.BLUE));
                case 4 -> tooltip.add(Component.translatable("info.mocreatures.stingdefault4").withStyle(ChatFormatting.BLUE));
                case 5 -> tooltip.add(Component.translatable("info.mocreatures.stingdefault5").withStyle(ChatFormatting.BLUE));
                default -> {
                }
            }
        }
    }
}
