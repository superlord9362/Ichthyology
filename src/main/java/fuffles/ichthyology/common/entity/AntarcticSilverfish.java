package fuffles.ichthyology.common.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import com.google.common.base.Predicate;
import com.mojang.datafixers.DataFixUtils;

import fuffles.ichthyology.init.ModItems;
import fuffles.ichthyology.init.ModSoundEvents;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class AntarcticSilverfish extends AbstractIchthyologySchoolingFish {
	public static final Map<UUID, List<AntarcticSilverfish>> BOID_GROUPS = new HashMap<>();
	private UUID boidGroupId = null;
	private int boidRejoinCooldown = 0;
	private static final int HURT_REJOIN_COOLDOWN = 60;

	private void joinBoidGroup(UUID groupId) {
		leaveBoidGroup();
		boidGroupId = groupId;
		BOID_GROUPS.computeIfAbsent(groupId, k -> new ArrayList<>()).add(this);
	}

	private void leaveBoidGroup() {
		if (boidGroupId != null) {
			List<AntarcticSilverfish> members = BOID_GROUPS.get(boidGroupId);
			if (members != null) {
				members.remove(this);
				if (members.isEmpty()) {
					BOID_GROUPS.remove(boidGroupId);
				}
			}
			boidGroupId = null;
		}
	}

	private void disbandBoidGroup() {
		if (boidGroupId == null) return;
		List<AntarcticSilverfish> members = BOID_GROUPS.remove(boidGroupId);
		if (members != null) {
			for (AntarcticSilverfish fish : new ArrayList<>(members)) {
				fish.boidGroupId = null;
				fish.boidRejoinCooldown = HURT_REJOIN_COOLDOWN;
			}
		}
		boidGroupId = null;
	}

	private List<AntarcticSilverfish> getBoidGroupMembers() {
		if (boidGroupId == null) return List.of();
		List<AntarcticSilverfish> members = BOID_GROUPS.get(boidGroupId);
		return members != null ? members : List.of();
	}
	
	public AntarcticSilverfish(EntityType<? extends WaterAnimal> p_30341_, Level p_30342_) {
		super(p_30341_, p_30342_);
	}

	@Override
	public void remove(RemovalReason reason) {
		leaveBoidGroup();
		super.remove(reason);
	}

	@Override
	public boolean hurt(DamageSource source, float amount) {
		boolean wasHurt = super.hurt(source, amount);
		if (wasHurt) {
			disbandBoidGroup();
		}
		return wasHurt;
	}

	@Override
	public int getMaxSchoolSize() {
		return 20;
	}

	@Override
	protected void playSwimSound(float pVolume) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 2.0D);
	}

	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1, 10));
		this.goalSelector.addGoal(5, new AntarcticSilverfishFollowFlockLeaderGoal(this));
		this.goalSelector.addGoal(5, new BoidGoal(this, 0.5f, 0.2f, 8 / 20f, 1 / 20f));
		this.goalSelector.addGoal(3, new StayInWaterGoal(this));
		this.goalSelector.addGoal(2, new LimitSpeedAndLookInVelocityDirectionGoal(this, 0.2f, 0.4f));
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSoundEvents.ANTARCTIC_SILVERFISH_DEATH;
	}

	@Override
	protected SoundEvent getHurtSound(@NotNull DamageSource pDamageSource) {
		return ModSoundEvents.ANTARCTIC_SILVERFISH_HURT;
	}

	@Override
	protected SoundEvent getFlopSound() {
		return ModSoundEvents.ANTARCTIC_SILVERFISH_FLOP;
	}

	class AntarcticSilverfishFollowFlockLeaderGoal extends Goal {
		@SuppressWarnings("unused")
		private static final int INTERVAL_TICKS = 200;
		private final AntarcticSilverfish mob;
		private int timeToRecalcPath;
		private int nextStartTick;

		public AntarcticSilverfishFollowFlockLeaderGoal(AntarcticSilverfish p_25249_) {
			this.mob = p_25249_;
			this.nextStartTick = this.nextStartTick(p_25249_);
		}

		protected int nextStartTick(AntarcticSilverfish p_25252_) {
			return reducedTickDelay(200 + p_25252_.getRandom().nextInt(200) % 20);
		}

		public boolean canUse() {
			if (this.mob.hasFollowers()) {
				return false;
			} else if (this.mob.isFollower()) {
				return true;
			} else if (this.nextStartTick > 0) {
				--this.nextStartTick;
				return false;
			} else {
				this.nextStartTick = this.nextStartTick(this.mob);
				Predicate<AntarcticSilverfish> predicate = (p_25258_) -> {
					return p_25258_.canBeFollowed() || !p_25258_.isFollower();
				};
				List<? extends AntarcticSilverfish> list = this.mob.level().getEntitiesOfClass(this.mob.getClass(), this.mob.getBoundingBox().inflate(8.0D, 8.0D, 8.0D), predicate);
				AntarcticSilverfish abstractschoolingfish = DataFixUtils.orElse(list.stream().filter(AntarcticSilverfish::canBeFollowed).findAny(), this.mob);
				abstractschoolingfish.addFollowers(list.stream().filter((p_25255_) -> {
					return !p_25255_.isFollower();
				}));
				return this.mob.isFollower();
			}
		}

		public boolean canContinueToUse() {
			return this.mob.isFollower() && this.mob.inRangeOfLeader();
		}

		public void start() {
			this.timeToRecalcPath = 0;
		}

		public void stop() {
			this.mob.stopFollowing();
		}

		public void tick() {
			if (--this.timeToRecalcPath <= 0) {
				this.timeToRecalcPath = this.adjustedTickDelay(10);
				this.mob.pathToLeader();
			}
		}
	}

	@Override
	public ItemStack getBucketItemStack() {
		return new ItemStack(ModItems.ANTARCTIC_SILVERFISH_BUCKET);
	}

	class BoidGoal extends Goal {
		public static final Logger LOGGER = LogManager.getLogger();

		public final float separationInfluence;
		public final float separationRange;
		public final float alignmentInfluence;
		public final float cohesionInfluence;

		private final AntarcticSilverfish mob; 
		private int timeToFindNearbyEntities;
		private int timeToManageGroups;

		List<AntarcticSilverfish> groupMates;

		private boolean enabled = true;

		private static final int GROUP_MANAGEMENT_INTERVAL = 60;

		public BoidGoal(Mob mob, float separationInfluence, float separationRange, float alignmentInfluence, float cohesionInfluence) {
			timeToFindNearbyEntities = 0;
			timeToManageGroups = mob.getRandom().nextInt(GROUP_MANAGEMENT_INTERVAL);

			this.mob = (AntarcticSilverfish) mob;
			this.separationInfluence = separationInfluence;
			this.separationRange = separationRange;
			this.alignmentInfluence = alignmentInfluence;
			this.cohesionInfluence = cohesionInfluence;
			this.groupMates = new ArrayList<>();
		}

		@Override
		public boolean canUse() {
			return true;
		}

		@Override
		public void tick() {
			if (!enabled) return;

			if (mob.boidRejoinCooldown > 0) {
				mob.boidRejoinCooldown--;
			}

			if (--timeToFindNearbyEntities <= 0) {
			    timeToFindNearbyEntities = adjustedTickDelay(40);
			    refreshGroupMates();
			} else {
			    groupMates.removeIf(LivingEntity::isDeadOrDying);
			}

			if (--timeToManageGroups <= 0) {
			    timeToManageGroups = adjustedTickDelay(GROUP_MANAGEMENT_INTERVAL);
			    manageGroups();
			    refreshGroupMates();
			}

			if (groupMates.isEmpty()) {
			    return;
			}

			mob.addDeltaMovement(random());
			mob.addDeltaMovement(cohesion());
			mob.addDeltaMovement(alignment());
			mob.addDeltaMovement(separation());
		}

		private void refreshGroupMates() {
			if (mob.boidGroupId == null) {
				groupMates = new ArrayList<>(List.of(mob));
				return;
			}

			List<AntarcticSilverfish> members = mob.getBoidGroupMembers();
			groupMates = new ArrayList<>();
			for (AntarcticSilverfish fish : members) {
				if (!fish.isDeadOrDying()) {
					groupMates.add(fish);
				}
			}

			if (groupMates.isEmpty()) {
				LOGGER.warn("BoidGoal: group {} has no living members — cleaning up", mob.boidGroupId);
				mob.leaveBoidGroup();
				groupMates.add(mob);
			}
		}

		private void manageGroups() {
			pruneDeadMembers();

			List<AntarcticSilverfish> nearbyFish = mob.level().getEntitiesOfClass(AntarcticSilverfish.class, mob.getBoundingBox().inflate(8.0, 8.0, 8.0));

			int maxSize = mob.getMaxSchoolSize();

			for (AntarcticSilverfish fish : nearbyFish) {
				if (fish.boidGroupId == null && fish.boidRejoinCooldown <= 0) {
					assignToNearestGroup(fish, nearbyFish, maxSize);
				}
			}

			if (mob.boidGroupId != null) {
				List<AntarcticSilverfish> members = new ArrayList<>(mob.getBoidGroupMembers());
				if (members.size() > maxSize) {
					splitGroup(members);
				}
			}

			if (mob.boidGroupId != null) {
				migrateToCloserGroup(nearbyFish, maxSize);
			}
		}

		private void pruneDeadMembers() {
			List<UUID> emptyGroups = new ArrayList<>();
			for (Map.Entry<UUID, List<AntarcticSilverfish>> entry : BOID_GROUPS.entrySet()) {
				entry.getValue().removeIf(fish -> fish.isDeadOrDying() || fish.isRemoved());
				if (entry.getValue().isEmpty()) {
					emptyGroups.add(entry.getKey());
				}
			}
			for (UUID id : emptyGroups) {
				BOID_GROUPS.remove(id);
			}
		}

		private void assignToNearestGroup(AntarcticSilverfish fish, List<AntarcticSilverfish> nearby, int maxSize) {
			UUID bestGroup = null;
			double bestDist = Double.MAX_VALUE;

			for (AntarcticSilverfish other : nearby) {
				if (other == fish) continue;
				if (other.boidGroupId == null) continue;
				List<AntarcticSilverfish> members = BOID_GROUPS.get(other.boidGroupId);
				if (members == null || members.size() >= maxSize) continue;

				double dist = fish.position().distanceToSqr(centroid(members));
				if (dist < bestDist) {
					bestDist = dist;
					bestGroup = other.boidGroupId;
				}
			}

			if (bestGroup != null) {
				fish.joinBoidGroup(bestGroup);
			} else {
				UUID newId = UUID.randomUUID();
				fish.joinBoidGroup(newId);
			}
		}

		private void splitGroup(List<AntarcticSilverfish> members) {
			AntarcticSilverfish seedA = members.get(0);
			AntarcticSilverfish seedB = null;
			double maxDist = -1;

			for (AntarcticSilverfish candidate : members) {
				double dist = seedA.position().distanceToSqr(candidate.position());
				if (dist > maxDist) {
					maxDist = dist;
					seedB = candidate;
				}
			}

			if (seedB == null || seedB == seedA) return;

			UUID groupA = seedA.boidGroupId;
			UUID groupB = UUID.randomUUID();

			for (AntarcticSilverfish fish : members) {
				double distA = fish.position().distanceToSqr(seedA.position());
				double distB = fish.position().distanceToSqr(seedB.position());
				if (distA <= distB) {
					if (!groupA.equals(fish.boidGroupId)) {
						fish.joinBoidGroup(groupA);
					}
				} else {
					fish.joinBoidGroup(groupB);
				}
			}
		}

		private void migrateToCloserGroup(List<AntarcticSilverfish> nearbyFish, int maxSize) {
			if (mob.boidGroupId == null) return;

			Vec3 myGroupCentroid = centroid(mob.getBoidGroupMembers());

			for (AntarcticSilverfish fish : nearbyFish) {
				if (fish.boidGroupId == null) continue;
				if (fish.boidGroupId.equals(mob.boidGroupId)) continue;
				if (fish.boidRejoinCooldown > 0) continue;

				List<AntarcticSilverfish> otherGroupMembers = BOID_GROUPS.get(fish.boidGroupId);
				List<AntarcticSilverfish> myGroupMembers = mob.getBoidGroupMembers();
				if (otherGroupMembers == null) continue;
				if (myGroupMembers.size() >= maxSize) continue;
				if (otherGroupMembers.size() <= 1) continue;

				Vec3 otherGroupCentroid = centroid(otherGroupMembers);
				double distToOtherGroup = fish.position().distanceToSqr(otherGroupCentroid);
				double distToMyGroup    = fish.position().distanceToSqr(myGroupCentroid);

				if (distToMyGroup < distToOtherGroup * 0.75) {
					fish.joinBoidGroup(mob.boidGroupId);
					return;
				}
			}
		}

		private Vec3 centroid(List<AntarcticSilverfish> fish) {
			if (fish.isEmpty()) return mob.position();
			Vec3 sum = Vec3.ZERO;
			for (AntarcticSilverfish f : fish) {
				sum = sum.add(f.position());
			}
			return sum.scale(1.0 / fish.size());
		}

		public Vec3 random() {
			var velocity = mob.getDeltaMovement();
			if (Mth.abs((float) velocity.x) < 0.1 && Mth.abs((float) velocity.z) < 0.1)
				return new Vec3(randomSign() * 0.2, 0, randomSign() * 0.2);
			return Vec3.ZERO;
		}

		public int randomSign() {
			return mob.getRandom().nextBoolean() ? -1 : 1;
		}

		public Vec3 separation() {
			var c = Vec3.ZERO;
			for (AntarcticSilverfish nearbyMob : groupMates) {
				if (nearbyMob.position().subtract(mob.position()).length() < separationRange) {
					c = c.subtract(nearbyMob.position().subtract(mob.position()));
				}
			}
			return c.scale(separationInfluence);
		}

		public Vec3 alignment() {
			if (groupMates.isEmpty()) return Vec3.ZERO;
			var c = Vec3.ZERO;
			for (AntarcticSilverfish nearbyMob : groupMates) {
				c = c.add(nearbyMob.getDeltaMovement());
			}
			c = c.scale(1f / groupMates.size());
			c = c.subtract(mob.getDeltaMovement());
			return c.scale(alignmentInfluence);
		}

		public Vec3 cohesion() {
			if (groupMates.isEmpty()) return Vec3.ZERO;
			var c = Vec3.ZERO;
			for (AntarcticSilverfish nearbyMob : groupMates) {
				c = c.add(nearbyMob.position());
			}
			c = c.scale(1f / groupMates.size());
			c = c.subtract(mob.position());
			return c.scale(cohesionInfluence);
		}

		public static List<? extends Mob> getNearbyEntitiesOfSameClass(Mob mob) {
			Predicate<Mob> predicate = (_mob) -> true;
			return mob.level().getEntitiesOfClass(mob.getClass(), mob.getBoundingBox().inflate(4.0, 4.0, 4.0), predicate);
		}
	}

	class StayInWaterGoal extends Goal {
		private final Mob mob;

		public StayInWaterGoal(Mob mob) {
			this.mob = mob;
		}

		@Override
		public boolean canUse() {
			return true;
		}

		@Override
		public void tick() {
			var blockPos = mob.blockPosition();
			var blockAbove = mob.level().getBlockState(blockPos.above(2));
			var blockBelow = mob.level().getBlockState(blockPos.below(1));
			var amount = amount();

			if (blockAbove.getFluidState().isEmpty()) {
				mob.addDeltaMovement(new Vec3(0, -amount, 0));
			}

			if (blockBelow.getFluidState().isEmpty()) {
				mob.addDeltaMovement(new Vec3(0, amount, 0));
			}
		}

		float amount() {
			var amount = 0.1f;
			var dY = Mth.abs((float) mob.getDeltaMovement().y);
			if (dY > amount) {
				amount = dY;
			}
			return amount;
		}
	}

	class LimitSpeedAndLookInVelocityDirectionGoal extends Goal {
		private final Mob mob;
		private final float minSpeed;
		private final float maxSpeed;

		public LimitSpeedAndLookInVelocityDirectionGoal(Mob mob, float minSpeed, float maxSpeed) {
			this.mob = mob;
			this.minSpeed = minSpeed;
			this.maxSpeed = maxSpeed;
		}

		@Override
		public boolean canUse() {
			return true;
		}

		@Override
		public void tick() {
			var velocity = mob.getDeltaMovement();
			var speed = velocity.length();

			if (speed < minSpeed)
				velocity = velocity.normalize().scale(minSpeed);
			if (speed > maxSpeed)
				velocity = velocity.normalize().scale(maxSpeed);

			mob.setDeltaMovement(velocity);
			mob.lookAt(EntityAnchorArgument.Anchor.EYES, mob.position().add(velocity.scale(3)));
		}
	}
}