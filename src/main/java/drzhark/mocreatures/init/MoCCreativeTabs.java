/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.init;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.item.ItemHorseGuide;
import drzhark.mocreatures.item.MoCItemEgg;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MoCCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MoCConstants.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MOC_TAB = CREATIVE_MODE_TABS.register("mocreatures_tab", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mocreatures_tab"))
                    .icon(() -> new ItemStack(MoCItems.AMULET_FAIRY_FULL.get()))
                    .displayItems((params, output) -> {
                        for (DeferredHolder<Block, ? extends Block> blockEntry : MoCBlocks.BLOCKS.getEntries()) {
                            String blockPath = blockEntry.getId().getPath();
                            MoCBlocks.ITEMS.getEntries().stream()
                                    .filter(itemObj -> itemObj.getId().getPath().equals(blockPath))
                                    .findFirst()
                                    .ifPresent(itemObj -> output.accept(itemObj.get()));
                        }

                        for (DeferredHolder<Item, ? extends Item> itemEntry : MoCItems.ITEMS.getEntries()) {
                            Item item = itemEntry.get();
                            if (item == MoCItems.HORSE_GUIDE.get()) {
                                output.accept(ItemHorseGuide.createDisplayStack());
                                continue;
                            }
                            if (item instanceof MoCItemEgg eggItem) {
                                eggItem.fillItemCategory(output);
                            } else {
                                output.accept(item);
                            }
                        }
                    })
                    .build()
    );

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
