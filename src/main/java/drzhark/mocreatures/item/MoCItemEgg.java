/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.entity.item.MoCEntityEgg;
import drzhark.mocreatures.init.MoCDataComponents;
import drzhark.mocreatures.init.MoCEntities;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class MoCItemEgg extends MoCItem {

    public MoCItemEgg(Item.Properties properties) {
        super(properties.stacksTo(16));
    }

    public static int getEggType(ItemStack stack) {
        return stack.getOrDefault(MoCDataComponents.EGG_TYPE.get(), 0);
    }

    public static ItemStack createEggStack(Item item, int eggType) {
        ItemStack stack = new ItemStack(item);
        stack.set(MoCDataComponents.EGG_TYPE.get(), eggType);
        return stack;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!player.isCreative()) {
            stack.shrink(1);
        }

        if (!level.isClientSide && player.onGround()) {
            int eggType = getEggType(stack);
            if (eggType == 30) {
                eggType = 31; // Ostrich => Stolen Ostrich
            }

            MoCEntityEgg entityEgg = MoCEntities.EGG.get().create(level);
            if (entityEgg != null) {
                entityEgg.setEggType(eggType);
                entityEgg.setPos(player.getX(), player.getY(), player.getZ());
                entityEgg.setDeltaMovement(
                        (level.random.nextFloat() - level.random.nextFloat()) * 0.3F,
                        level.random.nextFloat() * 0.05F,
                        (level.random.nextFloat() - level.random.nextFloat()) * 0.3F
                );
                level.addFreshEntity(entityEgg);
            }
        }

        return InteractionResultHolder.success(stack);
    }

    public void fillItemCategory(CreativeModeTab.Output output) {
        // Add kept land egg variants to the creative tab
        addRange(output, 21, 28);  // Snakes
        addList(output, 30, 31);   // Ostriches
        addSingle(output, 33);     // Komodo
        addRange(output, 41, 45);  // Scorpions
        addRange(output, 50, 61);  // Wyverns
        addRange(output, 62, 66);  // Manticores
    }

    private void addSingle(CreativeModeTab.Output list, int type) {
        list.accept(createEggStack(this, type));
    }

    private void addRange(CreativeModeTab.Output list, int start, int end) {
        for (int i = start; i <= end; i++) {
            addSingle(list, i);
        }
    }

    private void addList(CreativeModeTab.Output list, int... values) {
        for (int value : values) {
            addSingle(list, value);
        }
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        int eggType = getEggType(stack);
        return super.getDescriptionId(stack) + "." + eggType;
    }
}
