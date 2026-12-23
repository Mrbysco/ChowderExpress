package com.mrbysco.chowderexpress.dispense;

import com.mojang.serialization.MapCodec;
import com.mrbysco.chowderexpress.entity.SoupCart;
import com.mrbysco.chowderexpress.platform.Services;
import com.mrbysco.chowderexpress.registration.CartRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.phys.Vec3;

public class PlaceSoupCartDispenseBehavior implements DispenseBehavior {
	public static final PlaceSoupCartDispenseBehavior INSTANCE = new PlaceSoupCartDispenseBehavior();
	public static final MapCodec<PlaceSoupCartDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	private PlaceSoupCartDispenseBehavior() {
	}

	@Override
	public DispenseBehavior.DispenseResult execute(BlockSource source, ItemStack dispensed) {
		Direction direction = source.state().getValue(DispenserBlock.FACING);
		ServerLevel level = source.level();
		Vec3 center = source.center();
		double spawnX = center.x() + direction.getStepX() * 1.125;
		double spawnY = Math.floor(center.y()) + direction.getStepY();
		double spawnZ = center.z() + direction.getStepZ() * 1.125;
		BlockPos front = source.pos().relative(direction);
		BlockState blockFront = level.getBlockState(front);
		double yOffset;
		if (blockFront.is(BlockTags.RAILS)) {
			if (getRailShape(blockFront, level, front).isSlope()) {
				yOffset = 0.6;
			} else {
				yOffset = 0.1;
			}
		} else {
			if (!blockFront.isAir()) {
				return DispenseBehavior.DispenseResult.failure();
			}

			BlockState blockBelow = level.getBlockState(front.below());
			if (!blockBelow.is(BlockTags.RAILS)) {
				return DispenseBehavior.DispenseResult.failure();
			}

			if (direction != Direction.DOWN && getRailShape(blockBelow, level, front.below()).isSlope()) {
				yOffset = -0.4;
			} else {
				yOffset = -0.9;
			}
		}

		Vec3 spawnPos = new Vec3(spawnX, spawnY + yOffset, spawnZ);
		SoupCart soupCart = new SoupCart(CartRegistry.SOUP_CART.get(), level, spawnPos.x, spawnPos.y, spawnPos.z);
		if (soupCart != null) {
			if (dispensed.has(DataComponents.CUSTOM_NAME)) {
				soupCart.setCustomName(dispensed.getHoverName());
			}
			level.addFreshEntity(soupCart);
			dispensed.shrink(1);
			return DispenseBehavior.DispenseResult.success(dispensed);
		} else {
			return DispenseBehavior.DispenseResult.failure();
		}

	}

	private static RailShape getRailShape(BlockState blockFront, ServerLevel level, BlockPos pos) {
		return blockFront.getBlock() instanceof BaseRailBlock ? Services.PLATFORM.getRailShape(blockFront, level, pos) : RailShape.NORTH_SOUTH;
	}

	@Override
	public MapCodec<PlaceSoupCartDispenseBehavior> codec() {
		return CartRegistry.DISPENSE_SOUP_CART.get();
	}
}
