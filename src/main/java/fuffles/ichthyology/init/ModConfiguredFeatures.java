package fuffles.ichthyology.init;

import fuffles.ichthyology.Ichthyology;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class ModConfiguredFeatures {

	public static final ResourceKey<ConfiguredFeature<?, ?>> DROOPY_SEA_PEN = registerConfiguredFeature("configured_droopy_sea_pen");
	public static final ResourceKey<ConfiguredFeature<?, ?>> ANTARCTIC_SEA_URCHIN = registerConfiguredFeature("configured_antarctic_sea_urchin");
	public static final ResourceKey<ConfiguredFeature<?, ?>> PENCIL_URCHIN = registerConfiguredFeature("configured_pencil_urchin");
	public static final ResourceKey<ConfiguredFeature<?, ?>> LOLLIPOP_SPONGE = registerConfiguredFeature("configured_lollipop_sponge");
	public static final ResourceKey<ConfiguredFeature<?, ?>> BOREAL_HORNY_SPONGE = registerConfiguredFeature("configured_boreal_horny_sponge");
	public static final ResourceKey<ConfiguredFeature<?, ?>> ANTARCTIC_ANEMONE = registerConfiguredFeature("configured_antarctic_anemone");
	public static final ResourceKey<ConfiguredFeature<?, ?>> STOMPHIA = registerConfiguredFeature("configured_stomphia");
	public static final ResourceKey<ConfiguredFeature<?, ?>> RED_ANTARCTIC_STARFISH = registerConfiguredFeature("configured_red_antarctic_starfish");
	public static final ResourceKey<ConfiguredFeature<?, ?>> ANTARCTIC_BRITTLE_STAR = registerConfiguredFeature("configured_antarctic_brittle_star");
	public static final ResourceKey<ConfiguredFeature<?, ?>> SEA_WHIP = registerConfiguredFeature("configured_sea_whip");
	public static final ResourceKey<ConfiguredFeature<?, ?>> GIANT_VOLCANO_SPONGE = registerConfiguredFeature("configured_giant_volcano_sponge");
	public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_ALGAE = registerConfiguredFeature("configured_ice_algae");
	public static final ResourceKey<ConfiguredFeature<?, ?>> BARNACLE = registerConfiguredFeature("configured_barnacle");

	public static final ResourceKey<ConfiguredFeature<?, ?>> STONE_ROCK = registerConfiguredFeature("configured_stone_rock");

	public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> bootstapContext) {
		FeatureUtils.register(bootstapContext, DROOPY_SEA_PEN, ModFeatures.DENSE_CLUSTER.get(), new BlockStateConfiguration(ModBlocks.DROOPY_SEA_PEN.defaultBlockState()));
		FeatureUtils.register(bootstapContext, ANTARCTIC_SEA_URCHIN, ModFeatures.DENSE_CLUSTER.get(), new BlockStateConfiguration(ModBlocks.ANTARCTIC_SEA_URCHIN.defaultBlockState()));
		FeatureUtils.register(bootstapContext, PENCIL_URCHIN, ModFeatures.PENCIL_URCHIN.get(),  new CountConfiguration(5));
		FeatureUtils.register(bootstapContext, LOLLIPOP_SPONGE, ModFeatures.DENSE_CLUSTER.get(), new BlockStateConfiguration(ModBlocks.LOLLIPOP_SPONGE.defaultBlockState()));
		FeatureUtils.register(bootstapContext, BOREAL_HORNY_SPONGE, ModFeatures.DENSE_CLUSTER.get(), new BlockStateConfiguration(ModBlocks.BOREAL_HORNY_SPONGE.defaultBlockState()));
		FeatureUtils.register(bootstapContext, ANTARCTIC_ANEMONE, ModFeatures.ANEMONES.get(), new BlockStateConfiguration(ModBlocks.ANTARCTIC_ANEMONE.defaultBlockState()));
		FeatureUtils.register(bootstapContext, STOMPHIA, ModFeatures.ANEMONES.get(), new BlockStateConfiguration(ModBlocks.STOMPHIA.defaultBlockState()));
		FeatureUtils.register(bootstapContext, RED_ANTARCTIC_STARFISH, ModFeatures.RED_ANTARCTIC_STARFISH.get(), new CountConfiguration(5));
		FeatureUtils.register(bootstapContext, ANTARCTIC_BRITTLE_STAR, ModFeatures.ANTARCTIC_BRITTLE_STAR.get(), new CountConfiguration(3));
		FeatureUtils.register(bootstapContext, SEA_WHIP, ModFeatures.SEA_WHIP.get(), new NoneFeatureConfiguration());
		FeatureUtils.register(bootstapContext, GIANT_VOLCANO_SPONGE, ModFeatures.GIANT_VOLCANO_SPONGE.get(), new NoneFeatureConfiguration());
		FeatureUtils.register(bootstapContext, ICE_ALGAE, ModFeatures.ICE_ALGAE.get(), new NoneFeatureConfiguration());
		FeatureUtils.register(bootstapContext, STONE_ROCK, ModFeatures.LARGE_ROCK.get(), new BlockStateConfiguration(Blocks.STONE.defaultBlockState()));
		FeatureUtils.register(bootstapContext, BARNACLE, ModFeatures.BARNACLE.get(), new NoneFeatureConfiguration());
	}

	public static ResourceKey<ConfiguredFeature<?, ?>> registerConfiguredFeature(String id) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(Ichthyology.ID, id));
	}
}
