/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class MoCItemTurtleSoup extends MoCItemFood {

    protected MoCItemTurtleSoup(MoCItemFood.Builder builder) {
        super(builder.setUsingConvertsTo(Items.BOWL));
    }

    public static class Builder extends MoCItemFood.Builder {
        public Builder(Item.Properties properties, int nutrition) {
            this(properties, nutrition, 0.6F, false);
        }

        public Builder(Item.Properties properties, int nutrition, float saturation, boolean isWolfFood) {
            this(properties, nutrition, saturation, isWolfFood, 32);
        }

        public Builder(Item.Properties properties, int nutrition, float saturation, boolean isWolfFood, int eatingSpeed) {
            super(properties, nutrition, saturation, isWolfFood, eatingSpeed);
        }

        @Override
        public MoCItemTurtleSoup build() {
            return new MoCItemTurtleSoup(this);
        }
    }
}
