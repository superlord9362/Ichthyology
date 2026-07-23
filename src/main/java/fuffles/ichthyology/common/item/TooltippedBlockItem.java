package fuffles.ichthyology.common.item;

import java.util.List;

import javax.annotation.Nullable;

import fuffles.ichthyology.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class TooltippedBlockItem extends BlockItem {
    public static final Style DEFAULT_STYLE = Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true);

	public TooltippedBlockItem(Block pBlock, Properties pProperties) {
		super(pBlock, pProperties);
	}
	
	public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
		if (stack.getItem() == ModItems.RED_ANTARCTIC_STARFISH_RED) {
			tooltip.add(Component.translatable("block.ichthyology.red_antarctic_starfish.red").withStyle(DEFAULT_STYLE));
		}
		if (stack.getItem() == ModItems.RED_ANTARCTIC_STARFISH_ORANGE) {
			tooltip.add(Component.translatable("block.ichthyology.red_antarctic_starfish.orange").withStyle(DEFAULT_STYLE));
		}
		if (stack.getItem() == ModItems.RED_ANTARCTIC_STARFISH_PINK) {
			tooltip.add(Component.translatable("block.ichthyology.red_antarctic_starfish.pink").withStyle(DEFAULT_STYLE));
		}
		if (stack.getItem() == ModItems.RED_ANTARCTIC_STARFISH_PURPLE) {
			tooltip.add(Component.translatable("block.ichthyology.red_antarctic_starfish.purple").withStyle(DEFAULT_STYLE));
		}
	}

}
