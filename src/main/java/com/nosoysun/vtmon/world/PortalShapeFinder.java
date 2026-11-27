package com.nosoysun.vtmon.world;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Mapping-independent search for the empty cells enclosed by a flat frame. */
public final class PortalShapeFinder {
	private static final int MAX_RADIUS = 32;
	private static final int MAX_COMPONENT_CELLS = 16384;
	private static final int MAX_INTERIOR_CELLS = 4096;
	private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

	private PortalShapeFinder() {
	}

	public interface Access {
		boolean isFrame(int u, int v);

		boolean isOpen(int u, int v);
	}

	public record Cell(int u, int v) {
	}

	public record Shape(List<Cell> interior) {
	}

	public static Shape findClosedFrame(Access access) {
		Cell origin = new Cell(0, 0);
		if (!access.isFrame(0, 0)) {
			return null;
		}

		Set<Cell> component = new HashSet<>();
		ArrayDeque<Cell> queue = new ArrayDeque<>();
		component.add(origin);
		queue.add(origin);
		int minU = 0;
		int maxU = 0;
		int minV = 0;
		int maxV = 0;

		while (!queue.isEmpty()) {
			Cell cell = queue.removeFirst();
			minU = Math.min(minU, cell.u());
			maxU = Math.max(maxU, cell.u());
			minV = Math.min(minV, cell.v());
			maxV = Math.max(maxV, cell.v());
			for (int[] direction : DIRECTIONS) {
				int nextU = cell.u() + direction[0];
				int nextV = cell.v() + direction[1];
				if (Math.abs(nextU) > MAX_RADIUS || Math.abs(nextV) > MAX_RADIUS) {
					if (access.isFrame(nextU, nextV)) {
						return null;
					}
					continue;
				}
				Cell next = new Cell(nextU, nextV);
				if (!component.contains(next) && access.isFrame(nextU, nextV)) {
					component.add(next);
					if (component.size() > MAX_COMPONENT_CELLS) {
						return null;
					}
					queue.addLast(next);
				}
			}
		}

		int width = maxU - minU + 1;
		int height = maxV - minV + 1;
		if (width < 3 || height < 3 || minU <= -MAX_RADIUS || maxU >= MAX_RADIUS
				|| minV <= -MAX_RADIUS || maxV >= MAX_RADIUS) {
			return null;
		}

		int paddedWidth = width + 2;
		int paddedHeight = height + 2;
		boolean[][] componentFrame = new boolean[paddedWidth][paddedHeight];
		boolean[][] otherFrame = new boolean[paddedWidth][paddedHeight];
		boolean[][] open = new boolean[paddedWidth][paddedHeight];
		for (int u = minU - 1; u <= maxU + 1; u++) {
			for (int v = minV - 1; v <= maxV + 1; v++) {
				int localU = u - minU + 1;
				int localV = v - minV + 1;
				Cell cell = new Cell(u, v);
				componentFrame[localU][localV] = component.contains(cell);
				if (!componentFrame[localU][localV]) {
					otherFrame[localU][localV] = access.isFrame(u, v);
					if (!otherFrame[localU][localV]) {
						open[localU][localV] = access.isOpen(u, v);
					}
				}
			}
		}

		boolean[][] outside = new boolean[paddedWidth][paddedHeight];
		for (int u = 0; u < paddedWidth; u++) {
			enqueueOutside(u, 0, componentFrame, outside, queue);
			enqueueOutside(u, paddedHeight - 1, componentFrame, outside, queue);
		}
		for (int v = 0; v < paddedHeight; v++) {
			enqueueOutside(0, v, componentFrame, outside, queue);
			enqueueOutside(paddedWidth - 1, v, componentFrame, outside, queue);
		}
		while (!queue.isEmpty()) {
			Cell cell = queue.removeFirst();
			for (int[] direction : DIRECTIONS) {
				enqueueOutside(cell.u() + direction[0], cell.v() + direction[1], componentFrame, outside, queue);
			}
		}

		List<Cell> interior = new ArrayList<>();
		boolean[][] inInterior = new boolean[paddedWidth][paddedHeight];
		for (int localU = 1; localU < paddedWidth - 1; localU++) {
			for (int localV = 1; localV < paddedHeight - 1; localV++) {
				if (componentFrame[localU][localV] || outside[localU][localV]) {
					continue;
				}
				if (otherFrame[localU][localV] || !open[localU][localV]) {
					return null;
				}
				Cell cell = new Cell(localU + minU - 1, localV + minV - 1);
				interior.add(cell);
				inInterior[localU][localV] = true;
				if (interior.size() > MAX_INTERIOR_CELLS) {
					return null;
				}
			}
		}
		if (interior.isEmpty()) {
			return null;
		}

		for (Cell cell : interior) {
			int localU = cell.u() - minU + 1;
			int localV = cell.v() - minV + 1;
			for (int[] direction : DIRECTIONS) {
				int nextU = localU + direction[0];
				int nextV = localV + direction[1];
				if (inInterior[nextU][nextV]) {
					continue;
				}
				if (!componentFrame[nextU][nextV]) {
					return null;
				}
			}
		}
		return new Shape(List.copyOf(interior));
	}

	private static void enqueueOutside(int u, int v, boolean[][] frame, boolean[][] visited,
			ArrayDeque<Cell> queue) {
		if (u >= 0 && v >= 0 && u < frame.length && v < frame[0].length
				&& !frame[u][v] && !visited[u][v]) {
			visited[u][v] = true;
			queue.addLast(new Cell(u, v));
		}
	}
}
