package com.nosoysun.vtmon.world;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class InterworldFrameBlock extends Block {
	public InterworldFrameBlock(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (!stack.is(Items.NETHER_STAR)) {
			return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
		}
		if (level.isClientSide) {
			return ItemInteractionResult.SUCCESS;
		}
		if (!InterworldPortal.activate(level, pos)) {
			player.displayClientMessage(Component.translatable("message.vtmon.interworld.portal_invalid_frame"), true);
			return ItemInteractionResult.CONSUME;
		}
		if (!player.getAbilities().instabuild) {
			stack.shrink(1);
		}
		return ItemInteractionResult.CONSUME;
	}
}
