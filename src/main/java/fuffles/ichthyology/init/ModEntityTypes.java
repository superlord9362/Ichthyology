package fuffles.ichthyology.init;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.entity.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes
{
	public static final RegistryRelay<EntityType<?>> REGISTRY = new RegistryRelay<>(Registries.ENTITY_TYPE, Ichthyology::id);

	private static <T extends Entity> EntityType<T> registerSimple(String id, EntityType.Builder<T> builder)
	{
		ResourceLocation resource = REGISTRY.createLocation(id);
		return REGISTRY.register(resource, builder.build(resource.toString()));
	}

	private static <T extends Entity> EntityType<T> registerFish(String id, EntityType.EntityFactory<T> factory, float width, float height)
	{
		return registerSimple(id, EntityType.Builder.of(factory, MobCategory.WATER_AMBIENT).sized(width, height));
	}

	public static final EntityType<AfricanCichlid> AFRICAN_CICHLID = registerFish("african_cichlid", AfricanCichlid::new, 0.4F, 0.1875F);
	public static final EntityType<Tilapia> TILAPIA = registerFish("tilapia", Tilapia::new, 0.4F, 0.3125F);
	public static final EntityType<Perch> PERCH = registerFish("perch", Perch::new, 0.4F, 0.275F);

	public static final EntityType<BlindCaveTetra> BLIND_CAVE_TETRA = registerFish("blind_cave_tetra", BlindCaveTetra::new, 0.4F, 0.1875F);
	public static final EntityType<NeonTetra> NEON_TETRA = registerFish("neon_tetra", NeonTetra::new, 0.4F, 0.25F);
	public static final EntityType<Goldfish> GOLDFISH = registerFish("goldfish", Goldfish::new, 0.4F, 0.1875F);
	public static final EntityType<Piranha> PIRANHA = registerFish("piranha", Piranha::new, 0.4F, 0.25F);
	public static final EntityType<Angelfish> ANGELFISH = registerFish("angelfish", Angelfish::new, 0.4F, 0.4375F);
	public static final EntityType<Carp> CARP = registerFish("carp", Carp::new, 0.45F, 0.3925F);
	public static final EntityType<Discus> DISCUS = registerFish("discus", Discus::new, 0.4F, 0.4375F);
	public static final EntityType<Pleco> PLECO = registerFish("pleco", Pleco::new, 0.4F, 0.1875F);
	public static final EntityType<Archerfish> ARCHERFISH = registerFish("archerfish", Archerfish::new, 0.4F, 0.25F);
	public static final EntityType<Mudskipper> MUDSKIPPER = registerFish("mudskipper", Mudskipper::new, 0.4F, 0.25F);
	public static final EntityType<Crayfish> CRAYFISH = registerFish("crayfish", Crayfish::new, 0.3F, 0.25F);
	public static final EntityType<Catfish> CATFISH = registerFish("catfish", Catfish::new, 0.875F, 0.375F);
	public static final EntityType<PeacockBass> PEACOCK_BASS = registerFish("peacock_bass", PeacockBass::new, 0.875F, 0.5625F);
	public static final EntityType<Gar> GAR = registerFish("gar", Gar::new, 0.875F, 0.3125F);
	public static final EntityType<FiddlerCrab> FIDDLER_CRAB = registerFish("fiddler_crab", FiddlerCrab::new, 0.375F, 0.375F);
	public static final EntityType<Sturgeon> STURGEON = registerFish("sturgeon", Sturgeon::new, 0.875F, 0.375F);
	public static final EntityType<Olm> OLM = registerFish("olm", Olm::new, 0.875F, 0.375F);
	public static final EntityType<Flowerhorn> FLOWERHORN = registerFish("flowerhorn", Flowerhorn::new, 0.4F, 0.5625F);

	public static final EntityType<AntarcticSilverfish> ANTARCTIC_SILVERFISH = registerFish("antarctic_silverfish", AntarcticSilverfish::new, 0.4F, 0.25F);
	public static final EntityType<Lanternfish> LANTERNFISH = registerFish("lanternfish", Lanternfish::new, 0.4F, 0.25F);
	public static final EntityType<AntarcticJellyfish> ANTARCTIC_JELLYFISH = registerFish("antarctic_jellyfish", AntarcticJellyfish::new, 0.4F, 0.5625F);
	public static final EntityType<Toothfish> TOOTHFISH = registerFish("toothfish", Toothfish::new, 1, 0.5F);
	
	public static final EntityType<ArcherfishSpit> ARCHERFISH_SPIT = registerSimple("archerfish_spit", EntityType.Builder.<ArcherfishSpit>of(ArcherfishSpit::new, MobCategory.MISC).sized(0.125F, 0.125F));
	
	public static final class Tags {
		public static final TagKey<EntityType<?>> CAVE_FISH = tag("cave_fish");
		public static final TagKey<EntityType<?>> FOREST_FISH = tag("forest_fish");
		public static final TagKey<EntityType<?>> CHERY_FISH = tag("cherry_fish");
		public static final TagKey<EntityType<?>> PLAINS_FISH = tag("plains_fish");
		public static final TagKey<EntityType<?>> SAVANNA_FISH = tag("savanna_fish");
		public static final TagKey<EntityType<?>> DESERT_FISH = tag("desert_fish");
		public static final TagKey<EntityType<?>> JUNGLE_FISH = tag("jungle_fish");
		public static final TagKey<EntityType<?>> RIVER_FISH = tag("river_fish");
		public static final TagKey<EntityType<?>> FROZEN_RIVER_FISH = tag("frozen_river_fish");
		public static final TagKey<EntityType<?>> SWAMP_FISH = tag("swamp_fish");
		public static final TagKey<EntityType<?>> MANGROVE_FISH = tag("mangrove_fish");
		public static final TagKey<EntityType<?>> DRIPSTONE_FISH = tag("dripstone_fish");
		public static final TagKey<EntityType<?>> DEEP_COLD_OCEAN_FISH = tag("deep_cold_ocean_fish");
		public static final TagKey<EntityType<?>> DEFAULT_FISH = tag("default_fish");
//		public static final TagKey<EntityType<?>> COLD_OCEAN_FISH = tag("cold_ocean_fish");
		public static final TagKey<EntityType<?>> FROZEN_OCEAN_FISH = tag("frozen_ocean_fish");
		public static final TagKey<EntityType<?>> WARM_OCEAN_FISH = tag("warm_ocean_fish");
//		public static final TagKey<EntityType<?>> LUKEWARM_OCEAN_FISH = tag("lukewarm_ocean_fish");
//		public static final TagKey<EntityType<?>> DEEP_LUKEWARM_OCEAN_FISH = tag("deep_lukewarm_ocean_fish");
		public static final TagKey<EntityType<?>> OCEAN_FISH = tag("ocean_fish");
		public static final TagKey<EntityType<?>> DEEP_OCEAN_FISH = tag("deep_ocean_fish");
		public static final TagKey<EntityType<?>> DEEP_FROZEN_OCEAN_FISH = tag("deep_frozen_ocean_fish");
		
		private static TagKey<EntityType<?>> tag(String path) {
			return TagKey.create(Registries.ENTITY_TYPE, Ichthyology.id(path));
		}
	}
	
}