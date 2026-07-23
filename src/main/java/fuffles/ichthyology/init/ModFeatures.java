package fuffles.ichthyology.init;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.world.level.levelgen.feature.AnemoneFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.AntarcticBrittleStarFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.AquaticSessileFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.BarnacleFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.DenseClusterFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.GiantVolcanoSpongeFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.IceAlgaeFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.LargeRockFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.RedAntarcticStarfishFeature;
import fuffles.ichthyology.common.world.level.levelgen.feature.SeaWhipFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
	
    public static final DeferredRegister<Feature<?>> REGISTER = DeferredRegister.create(ForgeRegistries.FEATURES, Ichthyology.ID);

    public static final RegistryObject<AquaticSessileFeature> PENCIL_URCHIN = REGISTER.register("pencil_urchin", () -> new AquaticSessileFeature(CountConfiguration.CODEC, ModBlocks.PENCIL_URCHIN));
    public static final RegistryObject<DenseClusterFeature> DENSE_CLUSTER = REGISTER.register("dense_cluster", () -> new DenseClusterFeature(BlockStateConfiguration.CODEC));
    public static final RegistryObject<AnemoneFeature> ANEMONES = REGISTER.register("anemones", () -> new AnemoneFeature(BlockStateConfiguration.CODEC));
    public static final RegistryObject<RedAntarcticStarfishFeature> RED_ANTARCTIC_STARFISH = REGISTER.register("red_antarctic_starfish", () -> new RedAntarcticStarfishFeature(CountConfiguration.CODEC));
    public static final RegistryObject<AntarcticBrittleStarFeature> ANTARCTIC_BRITTLE_STAR = REGISTER.register("antarctic_brittle_star", () -> new AntarcticBrittleStarFeature(CountConfiguration.CODEC));
    public static final RegistryObject<SeaWhipFeature> SEA_WHIP = REGISTER.register("sea_whip", () -> new SeaWhipFeature(NoneFeatureConfiguration.CODEC.stable()));
    public static final RegistryObject<GiantVolcanoSpongeFeature> GIANT_VOLCANO_SPONGE = REGISTER.register("giant_volcano_sponge", () -> new GiantVolcanoSpongeFeature(NoneFeatureConfiguration.CODEC.stable()));
    public static final RegistryObject<IceAlgaeFeature> ICE_ALGAE = REGISTER.register("ice_algae", () -> new IceAlgaeFeature(NoneFeatureConfiguration.CODEC.stable()));
	public static final RegistryObject<LargeRockFeature> LARGE_ROCK = REGISTER.register("large_rock", () -> new LargeRockFeature(BlockStateConfiguration.CODEC.stable()));
	public static final RegistryObject<BarnacleFeature> BARNACLE = REGISTER.register("barnacle", () -> new BarnacleFeature(NoneFeatureConfiguration.CODEC.stable()));
	
}
