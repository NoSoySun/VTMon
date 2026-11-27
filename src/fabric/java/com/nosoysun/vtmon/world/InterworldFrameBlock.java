package com.nosoysun.vtmon.world;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class InterworldFrameBlock extends Block {
	public InterworldFrameBlock(AbstractBlock.Settings settings) {
		super(settings);
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		return VoxelShapes.fullCube();
	}

	@Override
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
		ItemStack offering = player.getStackInHand(Hand.MAIN_HAND);
		if (!offering.isOf(Items.NETHER_STAR)) {
			offering = player.getStackInHand(Hand.OFF_HAND);
		}
		if (!offering.isOf(Items.NETHER_STAR)) {
			return ActionResult.PASS;
		}
		if (world.isClient) {
			return ActionResult.SUCCESS;
		}
		if (!InterworldPortal.activate(world, pos)) {
			player.sendMessage(Text.translatable("message.vtmon.interworld.portal_invalid_frame"), true);
			return ActionResult.CONSUME;
		}
		if (!player.isCreative()) {
			offering.decrement(1);
		}
		return ActionResult.CONSUME;
	}
}
