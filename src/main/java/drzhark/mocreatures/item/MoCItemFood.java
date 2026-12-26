/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public class MoCItemFood extends MoCItem {
    public int itemUseDuration;

    protected MoCItemFood(MoCItemFood.Builder builder) {
        super(builder.properties.food(builder.foodBuilder.build()));
        this.itemUseDuration = builder.itemUseDuration;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return itemUseDuration == 0 ? 32 : itemUseDuration;
    }

    public static class Builder {
        protected final FoodProperties.Builder foodBuilder;
        private final int itemUseDuration;
        protected final Item.Properties properties;

        public Builder(Item.Properties properties, int amount) {
            this(properties, amount, 0.6F, false);
        }

        public Builder(Item.Properties properties, int amount, float saturation, boolean isWolfFood) {
            this(properties, amount, saturation, isWolfFood, 32);
        }

        public Builder(Item.Properties properties, int amount, float saturation, boolean isWolfFood, int eatingSpeed) {
            this.properties = properties;
            this.foodBuilder = new FoodProperties.Builder().nutrition(amount).saturationModifier(saturation);
            this.itemUseDuration = eatingSpeed;
        }

        public Builder setAlwaysEdible() {
            this.foodBuilder.alwaysEdible();
            return this;
        }

        public Builder setPotionEffect(MobEffectInstance effectIn, float probability) {
            this.foodBuilder.effect(() -> new MobEffectInstance(effectIn), probability);
            return this;
        }

        public Builder setUsingConvertsTo(ItemLike item) {
            this.foodBuilder.usingConvertsTo(item);
            return this;
        }

        public MoCItemFood build() {
            return new MoCItemFood(this);
        }
    }
}
