package fuffles.ichthyology;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import fuffles.ichthyology.client.IchthyologyClient;
import fuffles.ichthyology.common.entity.*;
import fuffles.ichthyology.common.item.FishTyped;
import fuffles.ichthyology.data.IchthyologyData;
import fuffles.ichthyology.init.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.registries.RegisterEvent;

@Mod(Ichthyology.ID)
public class Ichthyology {

	public static final String ID = "ichthyology";
	public static final Logger LOG = LogUtils.getLogger();
    public static final List<Runnable> CALLBACKS = new ArrayList<>();

	public static ResourceLocation id(String path)
	{
		return new ResourceLocation(ID, path);
	}
	
	public Ichthyology() {
		IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		this.registerEvents(bus, MinecraftForge.EVENT_BUS);
	}

	private void registerEvents(IEventBus modBus, IEventBus forgeBus)
	{
		modBus.addListener(this::commonSetup);
		modBus.addListener(this::registerEntityAttributes);
		modBus.addListener(this::registerClient);

		ModCreativeTabs.REGISTER.register(modBus);
		ModPotions.POTIONS.register(modBus);
		ModBlockEntityTypes.REGISTER.register(modBus);
		ModFeatures.REGISTER.register(modBus);
		modBus.addListener((RegisterEvent event) -> RegistryRelay.registerAll(event));

		modBus.addListener(IchthyologyData::onGatherData);
		modBus.addListener(this::onSpawnPlacementRegister);

		forgeBus.addListener(EventPriority.LOWEST, this::onLivingDrops);

		if (FMLLoader.getDist() == Dist.CLIENT)
			Objects.requireNonNull(IchthyologyClient.getInstance()).registerEvents(modBus, forgeBus);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		ModPotions.brewingRecipes();
		ModEntityDataSerializers.register();
	}

	private void onLivingDrops(LivingDropsEvent event)
	{
		if (!event.isCanceled() && event.getSource().getEntity() instanceof ManipulatesMobDropsFromKills manipulant && !manipulant.manipulateDrops(event.getEntity(), event.getDrops(), event.getSource(), event.getLootingLevel()))
			event.setCanceled(true);
	}

	private void onSpawnPlacementRegister(SpawnPlacementRegisterEvent event)
	{
		SpawnPlacementRegisterEvent.Operation op = SpawnPlacementRegisterEvent.Operation.AND;
		event.register(ModEntityTypes.BLIND_CAVE_TETRA, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BlindCaveTetra::checkBlindCaveTetraSpawnRules, op);
		event.register(ModEntityTypes.GOLDFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.TILAPIA, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.AFRICAN_CICHLID, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.CARP, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.PIRANHA, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.PERCH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.DISCUS, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.ANGELFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.NEON_TETRA, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.PLECO, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.ARCHERFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.MUDSKIPPER, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mudskipper::checkMudskipperSpawnRules, op);
		event.register(ModEntityTypes.CRAYFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Crayfish::checkCrayfishSpawnRules, op);
		event.register(ModEntityTypes.CATFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Catfish::checkSurfaceAgeableFishSpawnRules, op);
		event.register(ModEntityTypes.PEACOCK_BASS, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PeacockBass::checkSurfaceAgeableFishSpawnRules, op);
		event.register(ModEntityTypes.GAR, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Gar::checkSurfaceAgeableFishSpawnRules, op);
		event.register(ModEntityTypes.FIDDLER_CRAB, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, op);
		event.register(ModEntityTypes.STURGEON, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Sturgeon::checkSurfaceAgeableFishSpawnRules, op);
		event.register(ModEntityTypes.OLM, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Olm::checkOlmSpawnRules, op);
		event.register(ModEntityTypes.FLOWERHORN, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.ANTARCTIC_SILVERFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.LANTERNFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.ANTARCTIC_JELLYFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, op);
		event.register(ModEntityTypes.TOOTHFISH, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Toothfish::checkSurfaceAgeableFishSpawnRules, op);
	}
	
	private void registerEntityAttributes(EntityAttributeCreationEvent event) {
		event.put(ModEntityTypes.BLIND_CAVE_TETRA, BlindCaveTetra.createAttributes().build());
		event.put(ModEntityTypes.GOLDFISH, Goldfish.createAttributes().build());
		event.put(ModEntityTypes.TILAPIA, Tilapia.createAttributes().build());
		event.put(ModEntityTypes.AFRICAN_CICHLID, AfricanCichlid.createAttributes().build());
		event.put(ModEntityTypes.CARP, Carp.createAttributes().build());
		event.put(ModEntityTypes.PIRANHA, Piranha.createAttributes().build());
		event.put(ModEntityTypes.PERCH, Perch.createAttributes().build());
		event.put(ModEntityTypes.DISCUS, Discus.createAttributes().build());
		event.put(ModEntityTypes.ANGELFISH, Angelfish.createAttributes().build());
		event.put(ModEntityTypes.NEON_TETRA, NeonTetra.createAttributes().build());
		event.put(ModEntityTypes.PLECO, Pleco.createAttributes().build());
		event.put(ModEntityTypes.ARCHERFISH, Archerfish.createAttributes().build());
		event.put(ModEntityTypes.MUDSKIPPER, Mudskipper.createAttributes().build());
		event.put(ModEntityTypes.CRAYFISH, Crayfish.createAttributes().build());
		event.put(ModEntityTypes.CATFISH, Catfish.createAttributes().build());
		event.put(ModEntityTypes.PEACOCK_BASS, PeacockBass.createAttributes().build());
		event.put(ModEntityTypes.GAR, Gar.createAttributes().build());
		event.put(ModEntityTypes.FIDDLER_CRAB, FiddlerCrab.createAttributes().build());
		event.put(ModEntityTypes.STURGEON, Sturgeon.createAttributes().build());
		event.put(ModEntityTypes.OLM, Olm.createAttributes().build());
		event.put(ModEntityTypes.FLOWERHORN, Flowerhorn.createAttributes().build());
		event.put(ModEntityTypes.ANTARCTIC_SILVERFISH, AntarcticSilverfish.createAttributes().build());
		event.put(ModEntityTypes.LANTERNFISH, Lanternfish.createAttributes().build());
		event.put(ModEntityTypes.ANTARCTIC_JELLYFISH, AntarcticJellyfish.createAttributes().build());
		event.put(ModEntityTypes.TOOTHFISH, Toothfish.createAttributes().build());
	}
	
	private void registerClient(FMLClientSetupEvent event) {
        CALLBACKS.forEach(Runnable::run);
        CALLBACKS.clear();
		FishTyped.bootstrap();
	}
}