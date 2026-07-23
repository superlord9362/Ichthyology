package fuffles.ichthyology.init;

import java.util.List;

import fuffles.ichthyology.Ichthyology;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountOnEveryLayerPlacement;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

@SuppressWarnings("deprecation")
public class ModPlacedFeatures {
	
	public static final ResourceKey<PlacedFeature> DROOPY_SEA_PEN = registerPlacedFeature("placed_droopy_sea_pen");
	public static final ResourceKey<PlacedFeature> COMMON_ANTARCTIC_SEA_URCHIN = registerPlacedFeature("placed_common_antarctic_sea_urchin");
	public static final ResourceKey<PlacedFeature> RARE_ANTARCTIC_SEA_URCHIN = registerPlacedFeature("placed_rare_antarctic_sea_urchin");
	public static final ResourceKey<PlacedFeature> COMMON_PENCIL_URCHIN = registerPlacedFeature("placed_common_pencil_urchin");
	public static final ResourceKey<PlacedFeature> RARE_PENCIL_URCHIN = registerPlacedFeature("placed_rare_pencil_urchin");
	public static final ResourceKey<PlacedFeature> LOLLIPOP_SPONGE = registerPlacedFeature("placed_lollipop_sponge");
	public static final ResourceKey<PlacedFeature> BOREAL_HORNY_SPONGE = registerPlacedFeature("placed_boreal_horny_sponge");
	public static final ResourceKey<PlacedFeature> COMMON_ANTARCTIC_ANEMONE = registerPlacedFeature("placed_common_antarctic_anemone");
	public static final ResourceKey<PlacedFeature> RARE_ANTARCTIC_ANEMONE = registerPlacedFeature("placed_rare_antarctic_anemone");
	public static final ResourceKey<PlacedFeature> STOMPHIA = registerPlacedFeature("placed_stomphia");
	public static final ResourceKey<PlacedFeature> RED_ANTARCTIC_STARFISH = registerPlacedFeature("placed_red_antarctic_starfish");
	public static final ResourceKey<PlacedFeature> RARE_ANTARCTIC_BRITTLE_STAR = registerPlacedFeature("placed_rare_antarctic_brittle_star");
	public static final ResourceKey<PlacedFeature> COMMON_ANTARCTIC_BRITTLE_STAR = registerPlacedFeature("placed_common_antarctic_brittle_star");
	public static final ResourceKey<PlacedFeature> COMMON_SEA_WHIP = registerPlacedFeature("placed_common_sea_whip");
	public static final ResourceKey<PlacedFeature> RARE_SEA_WHIP = registerPlacedFeature("placed_rare_sea_whip");
	public static final ResourceKey<PlacedFeature> GIANT_VOLCANO_SPONGE = registerPlacedFeature("placed_giant_volcano_sponge");
	public static final ResourceKey<PlacedFeature> ICE_ALGAE = registerPlacedFeature("placed_ice_algae");
	public static final ResourceKey<PlacedFeature> BARNACLE = registerPlacedFeature("placed_barnacle");
	public static final ResourceKey<PlacedFeature> BARNACLE_SHORE = registerPlacedFeature("placed_shore_barnacle");
	
	public static final ResourceKey<PlacedFeature> STONE_ROCK = registerPlacedFeature("placed_stone_rock");

	public static void bootstrap(BootstapContext<PlacedFeature> bootstapContext) {
		HolderGetter<ConfiguredFeature<?, ?>> holderGetter = bootstapContext.lookup(Registries.CONFIGURED_FEATURE);
		PlacementUtils.register(bootstapContext, DROOPY_SEA_PEN, holderGetter.getOrThrow(ModConfiguredFeatures.DROOPY_SEA_PEN), RarityFilter.onAverageOnceEvery(8), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, COMMON_ANTARCTIC_SEA_URCHIN, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_SEA_URCHIN), List.of(CountOnEveryLayerPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, RARE_ANTARCTIC_SEA_URCHIN, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_SEA_URCHIN), RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, COMMON_PENCIL_URCHIN, holderGetter.getOrThrow(ModConfiguredFeatures.PENCIL_URCHIN), List.of(CountOnEveryLayerPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, RARE_PENCIL_URCHIN, holderGetter.getOrThrow(ModConfiguredFeatures.PENCIL_URCHIN), RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, LOLLIPOP_SPONGE, holderGetter.getOrThrow(ModConfiguredFeatures.LOLLIPOP_SPONGE), List.of(CountOnEveryLayerPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, BOREAL_HORNY_SPONGE, holderGetter.getOrThrow(ModConfiguredFeatures.BOREAL_HORNY_SPONGE), List.of(CountOnEveryLayerPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, COMMON_ANTARCTIC_ANEMONE, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_ANEMONE), RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, STOMPHIA, holderGetter.getOrThrow(ModConfiguredFeatures.STOMPHIA), List.of(CountOnEveryLayerPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, RARE_ANTARCTIC_ANEMONE, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_ANEMONE), RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, RED_ANTARCTIC_STARFISH, holderGetter.getOrThrow(ModConfiguredFeatures.RED_ANTARCTIC_STARFISH), List.of(CountOnEveryLayerPlacement.of(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, RARE_ANTARCTIC_BRITTLE_STAR, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_BRITTLE_STAR), RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, COMMON_ANTARCTIC_BRITTLE_STAR, holderGetter.getOrThrow(ModConfiguredFeatures.ANTARCTIC_BRITTLE_STAR), List.of(CountOnEveryLayerPlacement.of(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, COMMON_SEA_WHIP, holderGetter.getOrThrow(ModConfiguredFeatures.SEA_WHIP), RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, RARE_SEA_WHIP, holderGetter.getOrThrow(ModConfiguredFeatures.SEA_WHIP), RarityFilter.onAverageOnceEvery(8), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, GIANT_VOLCANO_SPONGE, holderGetter.getOrThrow(ModConfiguredFeatures.GIANT_VOLCANO_SPONGE), RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
		PlacementUtils.register(bootstapContext, ICE_ALGAE, holderGetter.getOrThrow(ModConfiguredFeatures.ICE_ALGAE), List.of(CountOnEveryLayerPlacement.of(2), BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, STONE_ROCK, holderGetter.getOrThrow(ModConfiguredFeatures.STONE_ROCK), List.of(InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, BARNACLE, holderGetter.getOrThrow(ModConfiguredFeatures.BARNACLE), List.of(CountPlacement.of(25), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(35), VerticalAnchor.absolute(64)), BiomeFilter.biome()));
		PlacementUtils.register(bootstapContext, BARNACLE_SHORE, holderGetter.getOrThrow(ModConfiguredFeatures.BARNACLE), List.of(CountPlacement.of(55), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(35), VerticalAnchor.absolute(67)), BiomeFilter.biome()));
	}
	
	public static ResourceKey<PlacedFeature> registerPlacedFeature(String id) {
		return ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(Ichthyology.ID, id));
	}
	
}
