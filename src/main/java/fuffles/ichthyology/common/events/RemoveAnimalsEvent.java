package fuffles.ichthyology.common.events;

import fuffles.ichthyology.Ichthyology;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Ichthyology.ID)
public class RemoveAnimalsEvent {

	@SubscribeEvent
	public static void removeAnimalsFromBiomes(MobSpawnEvent.SpawnPlacementCheck event) {
		EntityType<?> mob = event.getEntityType();
		Holder<Biome> biome = event.getLevel().getBiome(event.getPos());
		MobSpawnType spawnType = event.getSpawnType();
		if (spawnType != MobSpawnType.NATURAL && spawnType != MobSpawnType.CHUNK_GENERATION) {
			return;
		}
		if ((biome.is(Biomes.RIVER) || biome.is(Biomes.FROZEN_RIVER)) && mob == EntityType.SQUID) {
			event.setResult(Event.Result.DENY);
		}
		if ((biome.is(Biomes.FROZEN_OCEAN) || biome.is(Biomes.DEEP_FROZEN_OCEAN)) && mob == EntityType.SALMON) {
			event.setResult(Event.Result.DENY);
		}
	}

}
