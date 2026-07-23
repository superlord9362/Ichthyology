package fuffles.ichthyology.client;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.entity.model.*;
import fuffles.ichthyology.client.entity.renderer.*;
import fuffles.ichthyology.init.ModBlockEntityTypes;
import fuffles.ichthyology.init.ModBlocks;
import fuffles.ichthyology.init.ModEntityTypes;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = Ichthyology.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
	
	@SubscribeEvent
	public static void init(final FMLClientSetupEvent event) {
		setupBlockRenders();
	}
	private static ModelLayerLocation modelLayer(String id, String layer)
	{
		return new ModelLayerLocation(Ichthyology.id(id), layer);
	}

	private static ModelLayerLocation modelLayer(String id)
	{
		return ClientEvents.modelLayer(id, "main");
	}

	public static final ModelLayerLocation BLIND_CAVE_TETRA = modelLayer("blind_cave_tetra");
	public static final ModelLayerLocation GOLDFISH = modelLayer("goldfish");
	public static final ModelLayerLocation TILAPIA = modelLayer("tilapia");
	public static final ModelLayerLocation AFRICAN_CICHLID = modelLayer("african_cichlid");
	public static final ModelLayerLocation CARP = modelLayer("carp");
	public static final ModelLayerLocation PIRANHA = modelLayer("piranha");
	public static final ModelLayerLocation PERCH = modelLayer("perch");
	public static final ModelLayerLocation DISCUS = modelLayer("discus");
	public static final ModelLayerLocation ANGELFISH = modelLayer("angelfish");
	public static final ModelLayerLocation NEON_TETRA = modelLayer("neon_tetra");
	public static final ModelLayerLocation PLECO = modelLayer("pleco");
	public static final ModelLayerLocation ARCHERFISH = modelLayer("archerfish");
	public static final ModelLayerLocation MUDSKIPPER = modelLayer("mudskipper");
	public static final ModelLayerLocation CRAYFISH = modelLayer("crayfish");
	public static final ModelLayerLocation CATFISH = modelLayer("catfish");
	public static final ModelLayerLocation CATFISH_BABY = modelLayer("catfish", "baby");
	public static final ModelLayerLocation PEACOCK_BASS = modelLayer("peacock_bass");
	public static final ModelLayerLocation PEACOCK_BASS_BABY = modelLayer("peacock_bass_baby");
	public static final ModelLayerLocation GAR = modelLayer("gar");
	public static final ModelLayerLocation GAR_BABY = modelLayer("gar_baby");
	public static final ModelLayerLocation STURGEON = modelLayer("sturgeon");
	public static final ModelLayerLocation STURGEON_BABY = modelLayer("sturgeon_baby");
	public static final ModelLayerLocation FIDDLER_CRAB = modelLayer("fiddler_crab");
	public static final ModelLayerLocation OLM = modelLayer("olm");
	public static final ModelLayerLocation FLOWERHORN = modelLayer("flowerhorn");
	public static final ModelLayerLocation RED_ANTARCTIC_STARFISH = modelLayer("red_antarctic_starfish");
	public static final ModelLayerLocation ANTARCTIC_BRITTLE_STAR = modelLayer("antarctic_brittle_star");
	public static final ModelLayerLocation ONE_STOMPHIA = modelLayer("one_stomphia");
	public static final ModelLayerLocation TWO_STOMPHIA = modelLayer("two_stomphia");
	public static final ModelLayerLocation THREE_STOMPHIA = modelLayer("three_stomphia");
	public static final ModelLayerLocation ANTARCTIC_SILVERFISH = modelLayer("antarctic_silverfish");
	public static final ModelLayerLocation LANTERNFISH = modelLayer("lanternfish");
	public static final ModelLayerLocation ANTARCTIC_JELLYFISH = modelLayer("antarctic_jellyfish");
	public static final ModelLayerLocation TOOTHFISH = modelLayer("toothfish");
	public static final ModelLayerLocation TOOTHFISH_BABY = modelLayer("toothfish_baby");
	
	@SubscribeEvent
	public static void registerEntityRenders(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ModEntityTypes.BLIND_CAVE_TETRA, BlindCaveTetraRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.GOLDFISH, GoldfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.TILAPIA, TilapiaRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.AFRICAN_CICHLID, AfricanCichlidRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.CARP, CarpRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.PIRANHA, PiranhaRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.PERCH, PerchRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.DISCUS, DiscusRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.ANGELFISH, AngelfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.NEON_TETRA, NeonTetraRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.PLECO, PlecoRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.ARCHERFISH, ArcherfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.ARCHERFISH_SPIT, ArcherfishSpitRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.MUDSKIPPER, MudskipperRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.CRAYFISH, CrayfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.CATFISH, CatfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.PEACOCK_BASS, PeacockBassRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.GAR, GarRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.STURGEON, SturgeonRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.FIDDLER_CRAB, FiddlerCrabRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.OLM, OlmRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.FLOWERHORN, FlowerhornRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.ANTARCTIC_SILVERFISH, AntarcticSilverfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.LANTERNFISH, LanternfishRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.RED_ANTARCTIC_STARFISH.get(), RedAntarcticStarfishRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.STOMPHIA.get(), StomphiaRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.ANTARCTIC_JELLYFISH, AntarcticJellyfishRenderer::new);
		event.registerEntityRenderer(ModEntityTypes.TOOTHFISH, ToothfishRenderer::new);
	}
	
	@SubscribeEvent
	public static void registerLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(BLIND_CAVE_TETRA, BlindCaveTetraModel::createBodyLayer);
		event.registerLayerDefinition(GOLDFISH, GoldfishModel::createBodyLayer);
		event.registerLayerDefinition(TILAPIA, TilapiaModel::createBodyLayer);
		event.registerLayerDefinition(AFRICAN_CICHLID, AfricanCichlidModel::createBodyLayer);
		event.registerLayerDefinition(CARP, CarpModel::createBodyLayer);
		event.registerLayerDefinition(PIRANHA, PiranhaModel::createBodyLayer);
		event.registerLayerDefinition(PERCH, PerchModel::createBodyLayer);
		event.registerLayerDefinition(DISCUS, DiscusModel::createBodyLayer);
		event.registerLayerDefinition(ANGELFISH, AngelfishModel::createBodyLayer);
		event.registerLayerDefinition(NEON_TETRA, NeonTetraModel::createBodyLayer);
		event.registerLayerDefinition(PLECO, PlecoModel::createBodyLayer);
		event.registerLayerDefinition(ARCHERFISH, ArcherfishModel::createBodyLayer);
		event.registerLayerDefinition(MUDSKIPPER, MudskipperModel::createBodyLayer);
		event.registerLayerDefinition(CRAYFISH, CrayfishModel::createBodyLayer);
		event.registerLayerDefinition(CATFISH, CatfishModel::createBodyLayer);
		event.registerLayerDefinition(CATFISH_BABY, CatfishBabyModel::createBodyLayer);
		event.registerLayerDefinition(PEACOCK_BASS, PeacockBassModel::createBodyLayer);
		event.registerLayerDefinition(PEACOCK_BASS_BABY, PeacockBassBabyModel::createBodyLayer);
		event.registerLayerDefinition(GAR, GarModel::createBodyLayer);
		event.registerLayerDefinition(GAR_BABY, GarBabyModel::createBodyLayer);
		event.registerLayerDefinition(STURGEON, SturgeonModel::createBodyLayer);
		event.registerLayerDefinition(STURGEON_BABY, SturgeonBabyModel::createBodyLayer);
		event.registerLayerDefinition(FIDDLER_CRAB, FiddlerCrabModel::createBodyLayer);
		event.registerLayerDefinition(OLM, OlmModel::createBodyLayer);
		event.registerLayerDefinition(FLOWERHORN, FlowerhornModel::createBodyLayer);
		event.registerLayerDefinition(RED_ANTARCTIC_STARFISH, RedAntarcticStarfishModel::createBodyLayer);
		event.registerLayerDefinition(ANTARCTIC_BRITTLE_STAR, AntarcticBrittleStarModel::createBodyLayer);
		event.registerLayerDefinition(ONE_STOMPHIA, OneStomphiaModel::createBodyLayer);
		event.registerLayerDefinition(TWO_STOMPHIA, TwoStomphiaModel::createBodyLayer);
		event.registerLayerDefinition(THREE_STOMPHIA, ThreeStomphiaModel::createBodyLayer);
		event.registerLayerDefinition(ANTARCTIC_SILVERFISH, AntarcticSilverfishModel::createBodyLayer);
		event.registerLayerDefinition(LANTERNFISH, LanternfishModel::createBodyLayer);
		event.registerLayerDefinition(ANTARCTIC_JELLYFISH, AntarcticJellyfishModel::createBodyLayer);
		event.registerLayerDefinition(TOOTHFISH, ToothfishModel::createBodyLayer);
		event.registerLayerDefinition(TOOTHFISH_BABY, ToothfishBabyModel::createBodyLayer);
	}
	
	@SuppressWarnings("deprecation")
	public static void setupBlockRenders() {
		RenderType cutoutRenderType = RenderType.cutout();
//		RenderType cutoutMippedRenderType = RenderType.cutoutMipped();
		RenderType translucentRenderType = RenderType.translucent();
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.CATFISH_ROE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.PEACOCK_BASS_ROE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.GAR_ROE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.STURGEON_ROE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLM_EGGS, translucentRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.TOOTHFISH_ROE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(Blocks.FROGSPAWN, translucentRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.DROOPY_SEA_PEN, translucentRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.ICE_ALGAE, translucentRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.ANTARCTIC_SEA_URCHIN, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.PENCIL_URCHIN, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.LOLLIPOP_SPONGE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.BOREAL_HORNY_SPONGE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.ANTARCTIC_ANEMONE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.SEA_WHIP, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.GIANT_VOLCANO_SPONGE, cutoutRenderType);
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.BARNACLE, cutoutRenderType);
	}

}
