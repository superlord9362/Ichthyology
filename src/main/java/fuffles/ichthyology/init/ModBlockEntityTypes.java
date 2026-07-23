package fuffles.ichthyology.init;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.entity.block.RedAntarcticStarfishBlockEntity;
import fuffles.ichthyology.common.entity.block.StomphiaBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntityTypes {
	public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Ichthyology.ID);

	public static final RegistryObject<BlockEntityType<RedAntarcticStarfishBlockEntity>> RED_ANTARCTIC_STARFISH = REGISTER.register("red_antarctic_starfish", () -> BlockEntityType.Builder.of(RedAntarcticStarfishBlockEntity::new, ModBlocks.RED_ANTARCTIC_STARFISH_RED, ModBlocks.RED_ANTARCTIC_STARFISH_ORANGE, ModBlocks.RED_ANTARCTIC_STARFISH_PINK, ModBlocks.RED_ANTARCTIC_STARFISH_PURPLE, ModBlocks.ANTARCTIC_BRITTLE_STAR).build(null));
	public static final RegistryObject<BlockEntityType<StomphiaBlockEntity>> STOMPHIA = REGISTER.register("stomphia", () -> BlockEntityType.Builder.of(StomphiaBlockEntity::new, ModBlocks.STOMPHIA).build(null));
	
}
