/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

import java.util.Optional;

@EventBusSubscriber(modid = MoCConstants.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class MoCVillagerTrades {

    @SubscribeEvent
    public static void registerTrades(VillagerTradesEvent event) {
        var trades = event.getTrades();

        if (VillagerProfession.BUTCHER.equals(event.getType())) {
            trades.get(1).add((e, r) -> offer(MoCItems.OSTRICH_RAW.get(), 10 + r.nextInt(3), new ItemStack(Items.EMERALD), 10, 2, 0.05F));
            trades.get(2).add((e, r) -> offer(Items.EMERALD, 1, new ItemStack(MoCItems.OSTRICH_COOKED.get(), 5 + r.nextInt(3)), 10, 5, 0.05F));
        }

        if (VillagerProfession.CLERIC.equals(event.getType())) {
            trades.get(1).add((e, r) -> offer(MoCItems.ANCIENTSILVERSCRAP.get(), 4 + r.nextInt(3), new ItemStack(Items.EMERALD), 10, 2, 0.05F));
            trades.get(4).add((e, r) -> offer(Items.EMERALD, 1, new ItemStack(MoCItems.MYSTIC_PEAR.get(), 2 + r.nextInt(2)), 3, 15, 0.1F));
        }

        if (VillagerProfession.FISHERMAN.equals(event.getType())) {
            trades.get(1).add((e, r) -> offer(Items.EMERALD, 2 + r.nextInt(3), new ItemStack(MoCItems.FISH_NET.get()), 10, 5, 0.05F));
        }

        if (VillagerProfession.LEATHERWORKER.equals(event.getType())) {
            trades.get(1).add((e, r) -> offer(MoCItems.FUR.get(), 9 + r.nextInt(4), new ItemStack(Items.EMERALD), 10, 2, 0.05F));
            trades.get(1).add((e, r) -> offer(MoCItems.ANIMALHIDE.get(), 6 + r.nextInt(4), new ItemStack(Items.EMERALD), 10, 2, 0.05F));
        }

        if (VillagerProfession.LIBRARIAN.equals(event.getType())) {
            trades.get(1).add((e, r) -> new MerchantOffer(
                    new ItemCost(Items.PAPER, 1),
                    Optional.of(new ItemCost(Items.FEATHER, 1)),
                    new ItemStack(MoCItems.SCROLLFREEDOM.get()),
                    12, 10, 0.1F));
        }

        if (VillagerProfession.TOOLSMITH.equals(event.getType()) ||
                VillagerProfession.WEAPONSMITH.equals(event.getType()) ||
                VillagerProfession.ARMORER.equals(event.getType())) {
            trades.get(2).add((e, r) -> offer(Items.EMERALD, 4 + r.nextInt(3), new ItemStack(MoCItems.ANCIENTSILVERINGOT.get()), 10, 5, 0.05F));
            trades.get(2).add((e, r) -> offer(MoCItems.ANCIENTSILVERINGOT.get(), 3 + r.nextInt(2), new ItemStack(Items.EMERALD), 10, 5, 0.05F));
        }
    }

    private static MerchantOffer offer(ItemLike inItem, int inCount, ItemStack out, int maxUses, int xp, float priceMult) {
        return new MerchantOffer(new ItemCost(inItem, inCount), out, maxUses, xp, priceMult);
    }
}
