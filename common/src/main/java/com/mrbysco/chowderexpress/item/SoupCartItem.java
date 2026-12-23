package com.mrbysco.chowderexpress.item;

import com.mrbysco.chowderexpress.entity.SoupCart;
import com.mrbysco.chowderexpress.platform.Services;
import com.mrbysco.chowderexpress.registration.CartRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;

public class SoupCartItem extends Item {

	public SoupCartItem(Properties properties) {
		super(properties.stacksTo(1));
	}

	/**
	 * Called when a Block is right-clicked with this Item
	 */
	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos pos = context.getClickedPos();
		BlockState state = level.getBlockState(pos);
		if (!state.is(BlockTags.RAILS)) {
			return InteractionResult.FAIL;
		} else {
			ItemStack itemstack = context.getItemInHand();
			if (!level.isClientSide()) {
				RailShape shape = state.getBlock() instanceof BaseRailBlock ? Services.PLATFORM.getRailShape(state, level, pos) : RailShape.NORTH_SOUTH;
				double d0 = 0.0D;
				if (shape.isSlope()) {
					d0 = 0.5D;
				}

				SoupCart soupCart = new SoupCart(CartRegistry.SOUP_CART.get(), level,
						(double) pos.getX() + 0.5D, (double) pos.getY() + 0.0625D + d0, (double) pos.getZ() + 0.5D);
				if (itemstack.has(DataComponents.CUSTOM_NAME)) {
					soupCart.setCustomName(itemstack.getHoverName());
				}

				level.addFreshEntity(soupCart);
			}

			itemstack.shrink(1);
			return InteractionResult.SUCCESS;
		}
	}
}
