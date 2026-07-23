package fuffles.ichthyology.data;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jetbrains.annotations.NotNull;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.init.ModEntityTypes;
import fuffles.ichthyology.init.ModPlacedFeatures;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBiomeModifierProvider
{
	public static final ResourceKey<BiomeModifier> ADD_DROOPY_SEA_PENS = register("add_droopy_sea_pens");
	public static final ResourceKey<BiomeModifier> ADD_ICE_ALGAE = register("add_ice_algae");
	public static final ResourceKey<BiomeModifier> ADD_COMMON_ANTARCTIC_SEA_URCHINS = register("add_common_antarctic_sea_urchins");
	public static final ResourceKey<BiomeModifier> ADD_COMMON_PENCIL_URCHINS = register("add_common_pencil_urchins");
	public static final ResourceKey<BiomeModifier> ADD_RARE_PENCIL_URCHINS = register("add_rare_pencil_urchins");
	public static final ResourceKey<BiomeModifier> ADD_LOLLIPOP_SPONGES = register("add_lollipop_sponges");
	public static final ResourceKey<BiomeModifier> ADD_BOREAL_HORNY_SPONGES = register("add_boreal_horny_sponges");
	public static final ResourceKey<BiomeModifier> ADD_COMMON_ANTARCTIC_ANEMONES = register("add_common_antarctic_anemones");
	public static final ResourceKey<BiomeModifier> ADD_RARE_ANTARCTIC_ANEMONES = register("add_rare_antarctic_anemones");
	public static final ResourceKey<BiomeModifier> ADD_STOMPHIA = register("add_stomphia");
	public static final ResourceKey<BiomeModifier> ADD_RED_ANTARCTIC_STARFISH = register("add_red_antarctic_starfish");
	public static final ResourceKey<BiomeModifier> ADD_COMMON_SEA_WHIPS = register("add_common_sea_whips");
	public static final ResourceKey<BiomeModifier> ADD_RARE_SEA_WHIPS = register("add_rare_sea_whips");
	public static final ResourceKey<BiomeModifier> ADD_COMMON_ANTARCTIC_BRITTLE_STARS = register("add_common_antarctic_brittle_stars");
	public static final ResourceKey<BiomeModifier> ADD_RARE_ANTARCTIC_BRITTLE_STARS = register("add_rare_antarctic_brittle_stars");
	public static final ResourceKey<BiomeModifier> ADD_GIANT_VOLCANO_SPONGE = register("add_giant_volcano_sponge");
	public static final ResourceKey<BiomeModifier> ADD_STONE_ROCKS = register("add_stone_rocks");
	public static final ResourceKey<BiomeModifier> ADD_OCEAN_BARNACLES = register("add_ocean_barnacles");
	public static final ResourceKey<BiomeModifier> ADD_SHORE_BARNACLES = register("add_shore_barnacles");
	
    public static void bootstrap(BootstapContext<BiomeModifier> context)
    {
        registerSpawn(context, BiomeTags.IS_FOREST,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.GOLDFISH, 8, 2, 5),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CARP, 7, 2, 5)
        );
        registerSpawn(context, Biomes.CHERRY_GROVE,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.GOLDFISH, 8, 2, 5),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CARP, 7, 2, 5)
        );
        registerSpawn(context, Biomes.PLAINS,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.GOLDFISH, 8, 2, 5),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CARP, 7, 2, 5)
        );
        registerSpawn(context, BiomeTags.IS_SAVANNA,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.TILAPIA, 6, 1, 3),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.AFRICAN_CICHLID, 8, 4, 8)
        );
        registerSpawn(context, Biomes.DESERT,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.AFRICAN_CICHLID, 8, 4, 8)
        );
        registerSpawn(context, BiomeTags.IS_JUNGLE,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PIRANHA, 8, 3, 7),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.DISCUS, 12, 3, 6),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.ANGELFISH, 10, 2, 4),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.NEON_TETRA, 14, 6, 12),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PLECO, 6, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PEACOCK_BASS, 7, 1, 2)
        );
        registerSpawn(context, Biomes.RIVER,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PERCH, 8, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CRAYFISH, 10, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CATFISH, 7, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.STURGEON, 10, 1, 2)
        );
        registerSpawn(context, Biomes.FROZEN_RIVER,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PERCH, 8, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.STURGEON, 10, 1, 2)
        );
        registerSpawn(context, Biomes.SWAMP,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PERCH, 3, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.PLECO, 6, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CRAYFISH, 7, 1, 2),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.GAR, 8, 1, 2)
        );
        registerSpawn(context, Biomes.MANGROVE_SWAMP,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.ARCHERFISH, 7, 1, 3),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.MUDSKIPPER, 10, 1, 3),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.FIDDLER_CRAB, 8, 2, 4)
        );
        registerSpawn(context, Biomes.DRIPSTONE_CAVES,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.OLM, 5, 1, 2)
        );
        registerSpawn(context, Biomes.DEEP_COLD_OCEAN,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.STURGEON, 10, 1, 2),
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.LANTERNFISH, 10, 6, 12)
       );
        registerSpawn(context, BiomeTags.IS_BADLANDS,
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.CRAYFISH, 10, 1, 2)
        );
        registerSpawn(context, BiomeTags.IS_OVERWORLD,
                new MobSpawnSettings.SpawnerData(ModEntityTypes.BLIND_CAVE_TETRA, 10, 3, 6),
                new MobSpawnSettings.SpawnerData(ModEntityTypes.CRAYFISH, 5, 1, 2)
        );
        registerSpawn(context, Biomes.FROZEN_OCEAN,
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.ANTARCTIC_SILVERFISH, 10, 6, 12),
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.TOOTHFISH, 8, 1, 2)
        );
        registerSpawn(context, Biomes.DEEP_FROZEN_OCEAN,
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.LANTERNFISH, 10, 6, 12),
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.TOOTHFISH, 8, 1, 2)
       );
        registerSpawn(context, Biomes.DEEP_OCEAN,
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.LANTERNFISH, 10, 6, 12)
        );
        registerSpawn(context, Biomes.OCEAN,
        		new MobSpawnSettings.SpawnerData(ModEntityTypes.LANTERNFISH, 10, 6, 12)
        );
        context.register(ADD_ICE_ALGAE, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.ICE_ALGAE), GenerationStep.Decoration.TOP_LAYER_MODIFICATION));
        context.register(ADD_DROOPY_SEA_PENS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_OCEAN), getPlacedFeature(context, ModPlacedFeatures.DROOPY_SEA_PEN), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_COMMON_ANTARCTIC_SEA_URCHINS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.COMMON_ANTARCTIC_SEA_URCHIN), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_COMMON_PENCIL_URCHINS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.COMMON_PENCIL_URCHIN), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RARE_PENCIL_URCHINS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.RARE_PENCIL_URCHIN), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_LOLLIPOP_SPONGES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.LOLLIPOP_SPONGE), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_BOREAL_HORNY_SPONGES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.BOREAL_HORNY_SPONGE), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_COMMON_ANTARCTIC_ANEMONES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.COMMON_ANTARCTIC_ANEMONE), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RARE_ANTARCTIC_ANEMONES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.RARE_ANTARCTIC_ANEMONE), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_STOMPHIA, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.STOMPHIA), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_COMMON_SEA_WHIPS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.COMMON_SEA_WHIP), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RARE_SEA_WHIPS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.RARE_SEA_WHIP), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RED_ANTARCTIC_STARFISH, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.RED_ANTARCTIC_STARFISH), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_COMMON_ANTARCTIC_BRITTLE_STARS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.COMMON_ANTARCTIC_BRITTLE_STAR), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RARE_ANTARCTIC_BRITTLE_STARS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.RARE_ANTARCTIC_BRITTLE_STAR), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_GIANT_VOLCANO_SPONGE, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_FROZEN_OCEAN, Biomes.FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.GIANT_VOLCANO_SPONGE), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_STONE_ROCKS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN), getPlacedFeature(context, ModPlacedFeatures.STONE_ROCK), GenerationStep.Decoration.SURFACE_STRUCTURES));
        context.register(ADD_OCEAN_BARNACLES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.DEEP_COLD_OCEAN, Biomes.COLD_OCEAN, Biomes.OCEAN, Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.DEEP_OCEAN, Biomes.FROZEN_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN), getPlacedFeature(context, ModPlacedFeatures.BARNACLE), GenerationStep.Decoration.SURFACE_STRUCTURES));
        context.register(ADD_SHORE_BARNACLES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(getBiome(context, Biomes.MANGROVE_SWAMP, Biomes.STONY_SHORE), getPlacedFeature(context, ModPlacedFeatures.BARNACLE_SHORE), GenerationStep.Decoration.SURFACE_STRUCTURES));
    }

    private static void registerSpawn(BootstapContext<BiomeModifier> context, TagKey<Biome> biome, MobSpawnSettings.SpawnerData... spawns)
    {
        //-F: Substituting the usual # with _ for biome tags just in case the game complains
        registerSpawn(context, biome.location().getNamespace() + "/_" + biome.location().getPath() + "/add_spawns", context.lookup(Registries.BIOME).getOrThrow(biome), spawns);
    }

    private static void registerSpawn(BootstapContext<BiomeModifier> context, ResourceKey<Biome> biome, MobSpawnSettings.SpawnerData... spawns)
    {
        registerSpawn(context, biome.location().getNamespace() + "/" + biome.location().getPath() + "/add_spawns", HolderSet.direct(context.lookup(Registries.BIOME).getOrThrow(biome)), spawns);
    }

    private static void registerSpawn(BootstapContext<BiomeModifier> context, String id, HolderSet<Biome> biomes, MobSpawnSettings.SpawnerData... spawns)
    {
        registerSpawn(context, Ichthyology.id(id), biomes, spawns);
    }

    private static void registerSpawn(BootstapContext<BiomeModifier> context, ResourceLocation id, HolderSet<Biome> biomes, MobSpawnSettings.SpawnerData... spawns)
    {
        context.register(ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, id), new ForgeBiomeModifiers.AddSpawnsBiomeModifier(biomes, List.of(spawns)));
    }


	@SafeVarargs
	@NotNull
	private static HolderSet.Direct<PlacedFeature> getPlacedFeature(BootstapContext<BiomeModifier> context, ResourceKey<PlacedFeature>... placedFeature) {
		return HolderSet.direct(Stream.of(placedFeature).map(resourceKey -> context.lookup(Registries.PLACED_FEATURE).getOrThrow(resourceKey)).collect(Collectors.toList()));
	}

	@NotNull
	private static HolderSet.Direct<PlacedFeature> getPlacedFeature(BootstapContext<BiomeModifier> context, ResourceKey<PlacedFeature> placedFeature) {
		return HolderSet.direct(context.lookup(Registries.PLACED_FEATURE).getOrThrow(placedFeature));
	}

	@NotNull
	private static HolderSet.Direct<Biome> getBiome(BootstapContext<BiomeModifier> bootstapContext, ResourceKey<Biome> biome) {
		return HolderSet.direct(bootstapContext.lookup(Registries.BIOME).getOrThrow(biome));
	}

	@SafeVarargs
	@NotNull
	private static HolderSet.Direct<Biome> getBiome(BootstapContext<BiomeModifier> bootstapContext, ResourceKey<Biome>... biome) {
		return HolderSet.direct(Stream.of(biome).map(resourceKey -> bootstapContext.lookup(Registries.BIOME).getOrThrow(resourceKey)).collect(Collectors.toList()));
	}

	@SuppressWarnings("unused")
	private static HolderSet.Named<Biome> getBiome(BootstapContext<BiomeModifier> bootstapContex, TagKey<Biome> biome) {
		return bootstapContex.lookup(Registries.BIOME).getOrThrow(biome);
	}

	@NotNull
	private static ResourceKey<BiomeModifier> register(String name) {
		return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, new ResourceLocation(Ichthyology.ID, name));
	}

}