package fuffles.ichthyology.init;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.blocks.BarnacleBlock;
import fuffles.ichthyology.common.blocks.CrabBurrowingBlock;
import fuffles.ichthyology.common.blocks.FishRoeBlock;
import fuffles.ichthyology.common.blocks.FrozenOceanSessileBlock;
import fuffles.ichthyology.common.blocks.GiantVolcanoSpongeBlock;
import fuffles.ichthyology.common.blocks.IceAlgaeBlock;
import fuffles.ichthyology.common.blocks.RedAntarcticStarfishBlock;
import fuffles.ichthyology.common.blocks.SeaWhipBlock;
import fuffles.ichthyology.common.blocks.StomphiaBlock;
import fuffles.ichthyology.common.blocks.UrchinBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ModBlocks
{
    public static final RegistryRelay<Block> REGISTRY = new RegistryRelay<>(Registries.BLOCK, Ichthyology::id);

    private static FishRoeBlock registerEggs(String id, EntityType<? extends Mob> toSpawn) {
    	return REGISTRY.register(id + "_roe", new FishRoeBlock(() -> toSpawn, Block.Properties.copy(Blocks.FROGSPAWN)));
    }
    
    public static final Block CATFISH_ROE = registerEggs("catfish", ModEntityTypes.CATFISH);
    public static final Block PEACOCK_BASS_ROE = registerEggs("peacock_bass", ModEntityTypes.PEACOCK_BASS);
    public static final Block GAR_ROE = registerEggs("gar", ModEntityTypes.GAR);
    public static final Block STURGEON_ROE = registerEggs("sturgeon", ModEntityTypes.STURGEON);
    public static final Block TOOTHFISH_ROE = registerEggs("tootfish", ModEntityTypes.TOOTHFISH);
    public static final Block OLM_EGGS = REGISTRY.register("olm_eggs", new FishRoeBlock(() -> ModEntityTypes.OLM, Block.Properties.copy(Blocks.FROGSPAWN)));
    
    public static final Block MUD_WITH_CRAB = REGISTRY.register("mud_with_crab", new CrabBurrowingBlock(Blocks.MUD, BlockBehaviour.Properties.copy(Blocks.MUD).randomTicks()));
    public static final Block SAND_WITH_CRAB = REGISTRY.register("sand_with_crab", new CrabBurrowingBlock(Blocks.SAND, BlockBehaviour.Properties.copy(Blocks.SAND).randomTicks()));
    public static final Block RED_SAND_WITH_CRAB = REGISTRY.register("red_sand_with_crab", new CrabBurrowingBlock(Blocks.RED_SAND, BlockBehaviour.Properties.copy(Blocks.RED_SAND).randomTicks()));
    
    public static final Block DROOPY_SEA_PEN = REGISTRY.register("droopy_sea_pen", new FrozenOceanSessileBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ).lightLevel((level) -> {
    	return 3;
    })));
    public static final Block ANTARCTIC_SEA_URCHIN = REGISTRY.register("antarctic_sea_urchin", new UrchinBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block PENCIL_URCHIN = REGISTRY.register("pencil_urchin", new UrchinBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block LOLLIPOP_SPONGE = REGISTRY.register("lollipop_sponge", new FrozenOceanSessileBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block BOREAL_HORNY_SPONGE = REGISTRY.register("boreal_horny_sponge", new FrozenOceanSessileBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block ANTARCTIC_ANEMONE = REGISTRY.register("antarctic_anemone", new FrozenOceanSessileBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block STOMPHIA = REGISTRY.register("stomphia", new StomphiaBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block RED_ANTARCTIC_STARFISH_RED = REGISTRY.register("red_antarctic_starfish_red", new RedAntarcticStarfishBlock(RedAntarcticStarfishBlock.Types.RED, BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    public static final Block RED_ANTARCTIC_STARFISH_ORANGE = REGISTRY.register("red_antarctic_starfish_orange", new RedAntarcticStarfishBlock(RedAntarcticStarfishBlock.Types.ORANGE, BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    public static final Block RED_ANTARCTIC_STARFISH_PINK = REGISTRY.register("red_antarctic_starfish_pink", new RedAntarcticStarfishBlock(RedAntarcticStarfishBlock.Types.PINK, BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    public static final Block RED_ANTARCTIC_STARFISH_PURPLE = REGISTRY.register("red_antarctic_starfish_purple", new RedAntarcticStarfishBlock(RedAntarcticStarfishBlock.Types.PURPLE, BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    public static final Block ANTARCTIC_BRITTLE_STAR = REGISTRY.register("antarctic_brittle_star", new RedAntarcticStarfishBlock(RedAntarcticStarfishBlock.Types.BRITTLE_STAR, BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    public static final Block SEA_WHIP = REGISTRY.register("sea_whip", new SeaWhipBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block GIANT_VOLCANO_SPONGE = REGISTRY.register("giant_volcano_sponge", new GiantVolcanoSpongeBlock(BlockBehaviour.Properties.copy(Blocks.SPONGE)));
    public static final Block BARNACLE = REGISTRY.register("barnacle", new BarnacleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(0.2F).sound(SoundType.CORAL_BLOCK).speedFactor(0.6F).noOcclusion().pushReaction(PushReaction.DESTROY)));
    
    public static final Block ICE_ALGAE = REGISTRY.register("ice_algae", new IceAlgaeBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));
    
    public static final class Tags
    {
        public static final TagKey<Block> AMPHIBIOUS_EGGS = tag("amphibious_eggs");
        public static final TagKey<Block> STRIPPED_LOGS = tag("stripped_logs");
        public static final TagKey<Block> CATFISH_RESTING_SPOTS = tag("catfish_resting_spots");
        public static final TagKey<Block> BARNACLE_GROWTH_BLOCKS = tag("barnacle_growth_blocks");

        private static TagKey<Block> tag(String path)
        {
            return TagKey.create(Registries.BLOCK, Ichthyology.id(path));
        }
    }
}