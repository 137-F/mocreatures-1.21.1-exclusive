/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.MapCodec;
import drzhark.mocreatures.client.renderer.fx.MoCParticles;
import drzhark.mocreatures.config.biome.BiomeSpawnConfig;
import drzhark.mocreatures.entity.MoCEntityData;
import drzhark.mocreatures.entity.tameable.MoCPetMapData;
import drzhark.mocreatures.event.MoCEventHooks;
import drzhark.mocreatures.init.MoCBlocks;
import drzhark.mocreatures.init.MoCCreativeTabs;
import drzhark.mocreatures.init.MoCDataComponents;
import drzhark.mocreatures.init.MoCEntities;
import drzhark.mocreatures.init.MoCFeatures;
import drzhark.mocreatures.init.MoCItems;
import drzhark.mocreatures.init.MoCSoundEvents;
import drzhark.mocreatures.init.MoCSpawnEggs;
import drzhark.mocreatures.proxy.MoCClientFactory;
import drzhark.mocreatures.proxy.MoCProxy;
import drzhark.mocreatures.registry.MoCPOI;
import drzhark.mocreatures.util.MoCArmorMaterial;
import drzhark.mocreatures.world.MoCSpawnBiomeModifier;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.UUID;

@Mod(MoCConstants.MOD_ID)
public class MoCreatures {

    public static final Logger LOGGER = LogManager.getLogger(MoCConstants.MOD_ID);
    private static boolean debug = false;

    public static final String MOC_LOGO = ChatFormatting.WHITE + "[" + ChatFormatting.AQUA + MoCConstants.MOD_NAME + ChatFormatting.WHITE + "]";
    public static MoCreatures instance;
    public static MoCProxy proxy;
    public static GameProfile MOCFAKEPLAYER = new GameProfile(UUID.fromString("6E379B45-1111-2222-3333-2FE1A88BCD66"), "[MoCreatures]");
    public static Object2ObjectLinkedOpenHashMap<String, MoCEntityData> mocEntityMap = new Object2ObjectLinkedOpenHashMap<>();
    public static Object2ObjectOpenHashMap<EntityType<?>, MoCEntityData> entityMap = new Object2ObjectOpenHashMap<>();
    public static Int2ObjectOpenHashMap<Class<? extends Mob>> instaSpawnerMap = new Int2ObjectOpenHashMap<>();
    public MoCPetMapData mapData;

    public MoCreatures(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;

        proxy = FMLEnvironment.dist.isClient() ? MoCClientFactory.create() : new MoCProxy();
        modEventBus.addListener(this::setup);
        NeoForge.EVENT_BUS.register(new MoCEventHooks());

        proxy.configInit();
        proxy.registerRenderers();
        proxy.registerRenderInformation();

        registerDeferredRegistries(modEventBus);

        final DeferredRegister<MapCodec<? extends BiomeModifier>> biomeModifiers =
                DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MoCConstants.MOD_ID);
        biomeModifiers.register("moc_spawns", MoCSpawnBiomeModifier::makeCodec);
        biomeModifiers.register(modEventBus);
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            LOGGER.info("Building Mo'Creatures world gen spawn lists");

            LOGGER.info("Initializing Mo'Creatures entity maps...");
            proxy.initializeMocEntityMap();
            LOGGER.info("Entity maps initialized with {} entities", entityMap.size());

            LOGGER.info("Initializing BiomeConfig during setup...");
            BiomeSpawnConfig.init();
            LOGGER.info("BiomeConfig initialized during setup");

            debug = proxy.debug;
            LOGGER.info("Mo'Creatures debug mode: {}", debug);
        });
    }

    public static boolean isServer(Level world) {
        return !world.isClientSide();
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setDebug(boolean debug) {
        MoCreatures.debug = debug;
        if (debug) {
            LOGGER.info("Mo'Creatures debug mode enabled");
        }
    }

    public static void registerDeferredRegistries(IEventBus modBus) {
        MoCDataComponents.DATA_COMPONENTS.register(modBus);
        MoCArmorMaterial.ARMOR_MATERIALS.register(modBus);
        MoCSoundEvents.SOUND_DEFERRED.register(modBus);
        MoCParticles.PARTICLES.register(modBus);
        MoCBlocks.BLOCKS.register(modBus);
        MoCBlocks.ITEMS.register(modBus);
        MoCEntities.ENTITY_TYPES.register(modBus);
        MoCSpawnEggs.SPAWN_EGGS.register(modBus);
        MoCItems.ITEMS.register(modBus);
        MoCFeatures.FEATURES.register(modBus);
        MoCCreativeTabs.register(modBus);
        MoCPOI.POI_TYPES.register(modBus);
    }
}
