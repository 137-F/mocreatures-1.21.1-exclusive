/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.item;

import drzhark.mocreatures.MoCConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;

public class MoCItemRecord extends MoCItem {

    public static final ResourceLocation RECORD_SHUFFLE_RESOURCE =
            ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "shuffling");

    public static final ResourceKey<JukeboxSong> SHUFFLING_SONG =
            ResourceKey.create(Registries.JUKEBOX_SONG, RECORD_SHUFFLE_RESOURCE);

    public MoCItemRecord(ResourceKey<JukeboxSong> songKey, Item.Properties properties) {
        super(properties.stacksTo(1).jukeboxPlayable(songKey));
    }
}
