package com.nosoysun.vtmon.world;

import com.nosoysun.vtmon.item.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class InterworldPortal {
	private static final int MAX_PORTAL_CELLS = 4096;

	private InterworldPortal() {
	}

	public static boolean activate(World world, BlockPos clickedFrame) {
		if (!(world instanceof ServerWorld serverWorld)
				|| (!World.OVERWORLD.equals(world.getRegistryKey())
						&& !InterworldTravel.DIMENSION.equals(world.getRegistryKey()))) {
			return false;
		}
		for (Direction.Axis axis : Direction.Axis.values()) {
			PortalInterior interior = findInterior(serverWorld, clickedFrame, axis, false);
			if (interior == null) {
				continue;
			}
			BlockState portalState = ModBlocks.INTERWORLD_PORTAL.getDefaultState()
					.with(InterworldPortalBlock.AXIS, axis)
					.with(InterworldPortalBlock.SEGMENT, 0);
			for (BlockPos pos : interior.positions()) {
				serverWorld.setBlockState(pos, portalState, 3);
			}
			return true;
		}
		return false;
	}

	public static void validate(ServerWorld world, BlockPos changedPortalBlock, Direction.Axis axis) {
		Set<BlockPos> portalComponent = collectPortalComponent(world, changedPortalBlock, axis);
		if (portalComponent.isEmpty()) {
			return;
		}
		for (BlockPos portalPos : portalComponent) {
			for (Direction direction : planeDirections(axis)) {
				BlockPos possibleFrame = portalPos.offset(direction);
				if (world.getBlockState(possibleFrame).isOf(ModBlocks.OCHRE_BLOCK)
						&& isIntactFrame(world, possibleFrame, axis)) {
					return;
				}
			}
		}
		for (BlockPos pos : portalComponent) {
			world.setBlockState(pos, Blocks.AIR.getDefaultState(), 3);
		}
	}

	private static boolean isIntactFrame(ServerWorld world, BlockPos framePos, Direction.Axis axis) {
		PortalInterior interior = findInterior(world, framePos, axis, true);
		if (interior == null) {
			return false;
		}
		for (BlockPos pos : interior.positions()) {
			BlockState state = world.getBlockState(pos);
			if (!state.isOf(ModBlocks.INTERWORLD_PORTAL)
					|| state.get(InterworldPortalBlock.AXIS) != axis) {
				return false;
			}
		}
		return true;
	}

	private static PortalInterior findInterior(World world, BlockPos origin, Direction.Axis axis, boolean allowPortal) {
		PortalShapeFinder.Shape shape = PortalShapeFinder.findClosedFrame(new PortalShapeFinder.Access() {
			@Override
			public boolean isFrame(int u, int v) {
				return world.getBlockState(toWorldPos(origin, axis, u, v)).isOf(ModBlocks.OCHRE_BLOCK);
			}

			@Override
			public boolean isOpen(int u, int v) {
				BlockState state = world.getBlockState(toWorldPos(origin, axis, u, v));
				return state.isAir() || (allowPortal && state.isOf(ModBlocks.INTERWORLD_PORTAL));
			}
		});
		if (shape == null) {
			return null;
		}
		List<BlockPos> positions = new ArrayList<>(shape.interior().size());
		for (PortalShapeFinder.Cell cell : shape.interior()) {
			positions.add(toWorldPos(origin, axis, cell.u(), cell.v()));
		}
		return new PortalInterior(positions);
	}

	private static BlockPos toWorldPos(BlockPos origin, Direction.Axis axis, int u, int v) {
		return switch (axis) {
			case X -> origin.add(0, u, v);
			case Y -> origin.add(u, 0, v);
			case Z -> origin.add(u, v, 0);
		};
	}

	private static Set<BlockPos> collectPortalComponent(ServerWorld world, BlockPos origin, Direction.Axis axis) {
		Set<BlockPos> visited = new HashSet<>();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		if (!isPortal(world, origin, axis)) {
			return visited;
		}
		visited.add(origin.toImmutable());
		queue.add(origin.toImmutable());
		while (!queue.isEmpty() && visited.size() <= MAX_PORTAL_CELLS) {
			BlockPos pos = queue.removeFirst();
			for (Direction direction : planeDirections(axis)) {
				BlockPos next = pos.offset(direction);
				if (!visited.contains(next) && isPortal(world, next, axis)) {
					visited.add(next.toImmutable());
					queue.addLast(next.toImmutable());
				}
			}
		}
		return visited.size() > MAX_PORTAL_CELLS ? Set.of() : visited;
	}

	private static boolean isPortal(ServerWorld world, BlockPos pos, Direction.Axis axis) {
		BlockState state = world.getBlockState(pos);
		return state.isOf(ModBlocks.INTERWORLD_PORTAL) && state.get(InterworldPortalBlock.AXIS) == axis;
	}

	private static Direction[] planeDirections(Direction.Axis axis) {
		return switch (axis) {
			case X -> new Direction[]{Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH};
			case Y -> new Direction[]{Direction.EAST, Direction.WEST, Direction.NORTH, Direction.SOUTH};
			case Z -> new Direction[]{Direction.EAST, Direction.WEST, Direction.UP, Direction.DOWN};
		};
	}

	private record PortalInterior(List<BlockPos> positions) {
	}
}
