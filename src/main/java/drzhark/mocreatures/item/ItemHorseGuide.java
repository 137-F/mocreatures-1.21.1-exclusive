/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.client.MoCClientHooks;
import drzhark.mocreatures.init.MoCItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.Level;

import java.util.List;

public class ItemHorseGuide extends Item {

    public ItemHorseGuide(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            ItemStack bookStack = createBookStack();
            MoCClientHooks.openHorseGuideBook(bookStack);
        }
        return InteractionResultHolder.success(stack);
    }

    /**
     * Creates a 1.21.1 WrittenBookContent ItemStack describing the Exclusive Edition
     * streamlined horse progression (Vanilla Horse -> Zebra -> Zorse/Zonkey -> Mythicals).
     */
    private ItemStack createBookStack() {
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);

        List<Filterable<Component>> pages = List.of(
                page("Welcome to the Mo' Creatures Horse Guide!\n\n" +
                        "§lExclusive Edition§r\n\n" +
                        "Streamlined horse breeding that connects Vanilla Horses and Donkeys directly to Mo' Creatures' Zebras, hybrids, and 28 mythical steeds."),

                page("§lStep 1: Finding & Taming Zebras§r\n\n" +
                        "Wild Mo' Creatures horses spawn as §6Zebras§r.\n\n" +
                        "Wild Zebras flee from players unless you approach riding a tamed §6Vanilla Horse§r with rare markings (§lBlack Dots§r or §lWhite Field§r), or a tamed Zebra/Zorse."),

                page("§lStep 2: Hybrids§r\n\n" +
                        "§6Zebra:§r Chest carrier. Play a Jukebox nearby to see it shuffle!\n\n" +
                        "§6Zorse:§r Breed a tamed §lZebra§r + tamed §lVanilla Horse§r.\n\n" +
                        "§6Zonkey:§r Breed a tamed §lZebra§r + tamed §lVanilla Donkey§r (Chest Carrier)."),

                page("§lStep 3: Mythical Horses§r\n\n" +
                        "Transform a tamed §6Zorse§r using Essences:\n\n" +
                        "§4Nightmare:§r Give §lEssence of Fire§r to a Zorse (fire trail)\n\n" +
                        "§3Unicorn:§r Give §lEssence of Light§r to a Nightmare\n\n" +
                        "§8Bat Horse:§r Give §lEssence of Darkness§r to a Zorse"),

                page("§lWinged & Fairy Horses§r\n\n" +
                        "§6Pegasus:§r Give §lEssence of Light§r to a Bat Horse above Y=128\n\n" +
                        "§5Dark Pegasus:§r Give §lEssence of Darkness§r to a Pegasus (Chest Carrier)\n\n" +
                        "§dFairy Horses:§r Breed §3Unicorn§r + §6Pegasus§r (White, dyeable in 12 colors!) or §3Unicorn§r + §5Dark Pegasus§r (Black)."),

                page("§lGhost, Undead & Skeleton§r\n\n" +
                        "§bGhost Horses:§r Captured with Ghost Amulets when mythical steeds pass on.\n\n" +
                        "§8Undead:§r Use Essence of Undead. Eventually decays into a §7Skeleton§r horse.\n\n" +
                        "Restore health or reverse decay with Essence of Light/Undead."),

                page("§lBreeding & Care Tips§r\n\n" +
                        "• Enclose pairs in a quiet fenced area\n" +
                        "• Feed Bread, Sugar, or Golden Carrots\n" +
                        "• Only tamed horses will breed\n" +
                        "• Use §6Pet & Horse Amulets§r to safely store and transport prized mounts\n" +
                        "• Dye White Fairy Horses with dyes!")
        );

        WrittenBookContent content = new WrittenBookContent(
                Filterable.passThrough("Mo' Creatures Horse Guide"),
                "forgoted",
                0,
                pages,
                true
        );

        book.set(DataComponents.WRITTEN_BOOK_CONTENT, content);
        return book;
    }

    private static Filterable<Component> page(String text) {
        return Filterable.passThrough(Component.literal(text));
    }

    public static ItemStack createDisplayStack() {
        ItemStack stack = new ItemStack(MoCItems.HORSE_GUIDE.get());
        stack.set(DataComponents.CUSTOM_NAME,
                Component.literal("Mo' Creatures Horse Guide").withStyle(s -> s.withItalic(false)));
        stack.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("by forgoted").withStyle(s -> s.withColor(0x999999).withItalic(false))
        )));
        return stack;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
