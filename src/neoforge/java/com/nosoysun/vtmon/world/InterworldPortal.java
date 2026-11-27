package com.nosoysun.vtmon.world;

import com.nosoysun.vtmon.item.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class InterworldPortal {
	private static final int MAX_PORTAL_CELLS = 4096;

	private InterworldPortal() {
	}

	public static boolean activate(Level level, BlockPos clickedFrame) {
		if (!(level instanceof ServerLevel serverLevel)
				|| (!Level.OVERWORLD.equals(level.dimension())
						&& !InterworldTravel.DIMENSION.equals(level.dimension()))) {
			return false;
		}
		for (Direction.Axis axis : Direction.Axis.values()) {
			PortalInterior interior = findInterior(serverLevel, clickedFrame, axis, false);
			if (interior == null) {
				continue;
			}
			BlockState portalState = ModBlocks.INTERWORLD_PORTAL.get().defaultBlockState()
					.setValue(InterworldPortalBlock.AXIS, axis)
					.setValue(InterworldPortalBlock.SEGMENT, 0);
			for (BlockPos pos : interior.positions()) {
				serverLevel.setBlock(pos, portalState, 3);
			}
			return true;
		}
		return false;
	}

	public static void validate(ServerLevel level, BlockPos changedPortalBlock, Direction.Axis axis) {
		Set<BlockPos> portalComponent = collectPortalComponent(level, changedPortalBlock, axis);
		if (portalComponent.isEmpty()) {
			return;
		}
		for (BlockPos portalPos : portalComponent) {
			for (Direction direction : planeDirections(axis)) {
				BlockPos possibleFrame = portalPos.relative(direction);
				if (level.getBlockState(possibleFrame).is(ModBlocks.OCHRE_BLOCK.get())
						&& isIntactFrame(level, possibleFrame, axis)) {
					return;
				}
			}
		}
		for (BlockPos pos : portalComponent) {
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
		}
	}

	private static boolean isIntactFrame(ServerLevel level, BlockPos framePos, Direction.Axis axis) {
		PortalInterior interior = findInterior(level, framePos, axis, true);
		if (interior == null) {
			return false;
		}
		for (BlockPos pos : interior.positions()) {
			BlockState state = level.getBlockState(pos);
			if (!state.is(ModBlocks.INTERWORLD_PORTAL.get())
					|| state.getValue(InterworldPortalBlock.AXIS) != axis) {
				return false;
			}
		}
		return true;
	}

	private static PortalInterior findInterior(Level level, BlockPos origin, Direction.Axis axis, boolean allowPortal) {
		PortalShapeFinder.Shape shape = PortalShapeFinder.findClosedFrame(new PortalShapeFinder.Access() {
			@Override
			public boolean isFrame(int u, int v) {
				return level.getBlockState(toWorldPos(origin, axis, u, v)).is(ModBlocks.OCHRE_BLOCK.get());
			}

			@Override
			public boolean isOpen(int u, int v) {
				BlockState state = level.getBlockState(toWorldPos(origin, axis, u, v));
				return state.isAir() || (allowPortal && state.is(ModBlocks.INTERWORLD_PORTAL.get()));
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
			case X -> origin.offset(0, u, v);
			case Y -> origin.offset(u, 0, v);
			case Z -> origin.offset(u, v, 0);
		};
	}

	private static Set<BlockPos> collectPortalComponent(ServerLevel level, BlockPos origin, Direction.Axis axis) {
		Set<BlockPos> visited = new HashSet<>();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		if (!isPortal(level, origin, axis)) {
			return visited;
		}
		visited.add(origin.immutable());
		queue.add(origin.immutable());
		while (!queue.isEmpty() && visited.size() <= MAX_PORTAL_CELLS) {
			BlockPos pos = queue.removeFirst();
			for (Direction direction : planeDirections(axis)) {
				BlockPos next = pos.relative(direction);
				if (!visited.contains(next) && isPortal(level, next, axis)) {
					visited.add(next.immutable());
					queue.addLast(next.immutable());
				}
			}
		}
		return visited.size() > MAX_PORTAL_CELLS ? Set.of() : visited;
	}

	private static boolean isPortal(ServerLevel level, BlockPos pos, Direction.Axis axis) {
		BlockState state = level.getBlockState(pos);
		return state.is(ModBlocks.INTERWORLD_PORTAL.get())
				&& state.getValue(InterworldPortalBlock.AXIS) == axis;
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
