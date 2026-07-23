package fuffles.ichthyology.common;

import java.util.function.Supplier;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.entity.AntarcticSilverfish;
import fuffles.ichthyology.common.entity.Lanternfish;
import fuffles.ichthyology.common.entity.NeonTetra;
import fuffles.ichthyology.common.entity.Piranha;
import fuffles.ichthyology.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Ichthyology.ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CommonEvents {

	@SubscribeEvent
	public static void onLootLoad(LootTableLoadEvent event) {
		ResourceLocation name = event.getName();
		LootPool pool = event.getTable().getPool("main");
		if (name.equals(BuiltInLootTables.FISHING_FISH)) {
			addEntry(pool, getInjectEntry(new ResourceLocation(Ichthyology.ID, "inject/fishing"), 10, 1));
		}
	}

	private static LootPoolEntryContainer getInjectEntry(ResourceLocation location, int weight, int quality) {
		return LootTableReference.lootTableReference(location).setWeight(weight).setQuality(quality).build();
	}

	private static void addEntry(LootPool pool, LootPoolEntryContainer entry) {
		LootPoolEntryContainer[] newEntries = new LootPoolEntryContainer[pool.entries.length + 1];
		System.arraycopy(pool.entries, 0, newEntries, 0, pool.entries.length);
		newEntries[pool.entries.length] = entry;

		pool.entries = newEntries;
	}

	@SubscribeEvent
	public static void piranhaStripFleshEvent(LivingDeathEvent event) {
		if (event.getEntity() instanceof Zombie zombie) {
			if (zombie.getLastHurtByMob() != null) {
				if (zombie.getLastHurtByMob() instanceof Piranha) {
					Skeleton skeleton = new Skeleton(EntityType.SKELETON, zombie.level());
					skeleton.setPos(zombie.getX(), zombie.getY(), zombie.getZ());
					zombie.level().addFreshEntity(skeleton);	
				}
			}
		}
		if (event.getEntity() instanceof ZombieHorse zombieHorse) {
			if (zombieHorse.getLastHurtByMob() != null) {
				if (zombieHorse.getLastHurtByMob() instanceof Piranha) {
					SkeletonHorse skeletonHorse = new SkeletonHorse(EntityType.SKELETON_HORSE, zombieHorse.level());
					skeletonHorse.setPos(zombieHorse.getX(), zombieHorse.getY(), zombieHorse.getZ());
					zombieHorse.level().addFreshEntity(skeletonHorse);
				}
			}
		}
	}

	@SubscribeEvent
	public static void addCustomTrades(WandererTradesEvent event) {
		event.getGenericTrades().add(new VillagerTrades.ItemsForEmeralds(ModItems.FLOWERHORN_BUCKET, 5, 1, 12, 1));
		event.getGenericTrades().add(new VillagerTrades.ItemsForEmeralds(ModItems.GOLDFISH_BUCKET, 5, 1, 12, 1));
		event.getGenericTrades().add(new VillagerTrades.ItemsForEmeralds(ModItems.CARP_BUCKET, 5, 1, 12, 1));
	}

	@SubscribeEvent
	public static void onBlockClicked(RightClickBlock event) {
		Player player = event.getEntity();
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = event.getLevel().getBlockState(pos);
		if (player.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) {
			if (state.getBlock() == Blocks.FROGSPAWN) {
				if (!level.isClientSide()) {
					popResource(level, pos, new ItemStack(Items.FROGSPAWN, 1));
					level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
				}
				player.swing(InteractionHand.MAIN_HAND);
			}
		}
	}

	public static void popResource(Level pLevel, BlockPos pPos, ItemStack pStack) {
		double d0 = (double)EntityType.ITEM.getHeight() / 2.0D;
		double d1 = (double)pPos.getX() + 0.5D + Mth.nextDouble(pLevel.random, -0.25D, 0.25D);
		double d2 = (double)pPos.getY() + 0.5D + Mth.nextDouble(pLevel.random, -0.25D, 0.25D) - d0;
		double d3 = (double)pPos.getZ() + 0.5D + Mth.nextDouble(pLevel.random, -0.25D, 0.25D);
		popResource(pLevel, () -> {
			return new ItemEntity(pLevel, d1, d2, d3, pStack);
		}, pStack);
	}

	private static void popResource(Level pLevel, Supplier<ItemEntity> pItemEntitySupplier, ItemStack pStack) {
		if (!pLevel.isClientSide && !pStack.isEmpty() && pLevel.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) && !pLevel.restoringBlockSnapshots) {
			ItemEntity itementity = pItemEntitySupplier.get();
			itementity.setDefaultPickUpDelay();
			pLevel.addFreshEntity(itementity);
		}
	}

	@SubscribeEvent
	public static void onServerStopping(ServerStoppingEvent event) {
		AntarcticSilverfish.BOID_GROUPS.clear();
		NeonTetra.BOID_GROUPS.clear();
		Lanternfish.BOID_GROUPS.clear();
	}

}
