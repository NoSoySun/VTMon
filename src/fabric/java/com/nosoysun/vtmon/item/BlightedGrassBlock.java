package com.nosoysun.vtmon.item;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.SnowyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;

public class BlightedGrassBlock extends SnowyBlock {
	public BlightedGrassBlock(AbstractBlock.Settings settings) {
		super(settings);
	}

	@Override
	protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
			WorldAccess world, BlockPos pos, BlockPos neighborPos) {
		if (direction == Direction.UP && neighborState.isFullCube(world, neighborPos)) {
			return ModBlocks.WITHERED_DIRT.getDefaultState();
		}
		return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
	}

	@Override
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos,
			boolean notify) {
		if (!world.isClient && sourcePos.equals(pos.up())
				&& world.getBlockState(sourcePos).isFullCube(world, sourcePos)) {
			world.setBlockState(pos, ModBlocks.WITHERED_DIRT.getDefaultState(), Block.NOTIFY_ALL);
		}
		super.neighborUpdate(state, world, pos, sourceBlock, sourcePos, notify);
	}
}
