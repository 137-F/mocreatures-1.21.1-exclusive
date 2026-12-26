/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCTools;
import drzhark.mocreatures.init.MoCItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class MoCItemArmor extends ArmorItem {

    public MoCItemArmor(Item.Properties properties, Holder<ArmorMaterial> materialIn, Type type, int durabilityMultiplier) {
        super(materialIn, type, properties.durability(type.getDurability(durabilityMultiplier)));
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(itemStack, level, entity, slotId, isSelected);
        if (!level.isClientSide
                && this.getEquipmentSlot() == EquipmentSlot.FEET
                && entity instanceof Player player
                && player.tickCount % 40 == 0
                && player.getItemBySlot(EquipmentSlot.FEET) == itemStack) {
            MoCTools.updatePlayerArmorEffects(player);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if ((this == MoCItems.HELMET_SCORP_D.get()) || (this == MoCItems.PLATE_SCORP_D.get())
                || (this == MoCItems.LEGS_SCORP_D.get()) || (this == MoCItems.BOOTS_SCORP_D.get())) {
            tooltip.add(Component.translatable("info.mocreatures.setbonus").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("info.mocreatures.setbonusscorp1").withStyle(ChatFormatting.BLUE));
        }

        if ((this == MoCItems.HELMET_SCORP_F.get()) || (this == MoCItems.PLATE_SCORP_F.get())
                || (this == MoCItems.LEGS_SCORP_F.get()) || (this == MoCItems.BOOTS_SCORP_F.get())) {
            tooltip.add(Component.translatable("info.mocreatures.setbonus").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("info.mocreatures.setbonusscorp2").withStyle(ChatFormatting.BLUE));
        }

        if ((this == MoCItems.HELMET_SCORP_N.get()) || (this == MoCItems.PLATE_SCORP_N.get())
                || (this == MoCItems.LEGS_SCORP_N.get()) || (this == MoCItems.BOOTS_SCORP_N.get())) {
            tooltip.add(Component.translatable("info.mocreatures.setbonus").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("info.mocreatures.setbonusscorp3").withStyle(ChatFormatting.BLUE));
        }

        if ((this == MoCItems.HELMET_SCORP_C.get()) || (this == MoCItems.PLATE_SCORP_C.get())
                || (this == MoCItems.LEGS_SCORP_C.get()) || (this == MoCItems.BOOTS_SCORP_C.get())) {
            tooltip.add(Component.translatable("info.mocreatures.setbonus").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("info.mocreatures.setbonusscorp4").withStyle(ChatFormatting.BLUE));
        }

        if ((this == MoCItems.HELMET_SCORP_U.get()) || (this == MoCItems.PLATE_SCORP_U.get())
                || (this == MoCItems.LEGS_SCORP_U.get()) || (this == MoCItems.BOOTS_SCORP_U.get())) {
            tooltip.add(Component.translatable("info.mocreatures.setbonus").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("info.mocreatures.setbonusscorp5").withStyle(ChatFormatting.BLUE));
        }
    }
}
