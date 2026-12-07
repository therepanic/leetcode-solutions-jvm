package minimumStepsToTargetCell;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class MinimumStepsToTargetCell {
    public int minStepsToTarget(int[][] grid, int[] target) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(p -> p[2]));
        int[][] cache = new int[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            Arrays.fill(cache[i], Integer.MAX_VALUE);
            for (int j = 0; j < grid[i].length; j++) {
                boolean up = (grid[i][j] & (1 << 0)) == 1;
                boolean right = (grid[i][j] & (1 << 1)) == 2;
                boolean down = (grid[i][j] & (1 << 2)) == 4;
                boolean left = (grid[i][j] & (1 << 3)) == 8;
                if ((i == 0 && up) || (i == grid.length - 1 && down) || (j == 0 && left) || (j == grid[0].length - 1 && right)) {
                    heap.add(new int[] {i, j, 1});
                    cache[i][j] = 1;
                }
            }
        }
        if (heap.size() == 0) {
            return -1;
        }
        while (!heap.isEmpty()) {
            int[] poll = heap.poll();
            int i = poll[0];
            int j = poll[1];
            if (i == target[0] && j == target[1]) {
                return poll[2];
            }
            if (poll[2] != cache[i][j]) {
                continue;
            }
            boolean up = (grid[i][j] & (1)) == 1;
            boolean right = (grid[i][j] & (1 << 1)) == 2;
            boolean down = (grid[i][j] & (1 << 2)) == 4;
            boolean left = (grid[i][j] & (1 << 3)) == 8;
            if (down) {
                if (i + 1 < grid.length && poll[2] + 1 < cache[i + 1][j]) {
                    cache[i + 1][j] = poll[2] + 1;
                    heap.add(new int[] {i + 1, j, poll[2] + 1});
                }
            }
            if (right) {
                if (j + 1 < grid[0].length && poll[2] + 1 < cache[i][j + 1]) {
                    cache[i][j + 1] = poll[2] + 1;
                    heap.add(new int[] {i, j + 1, poll[2] + 1});
                }
            }
            if (left) {
                if (j - 1 >= 0 && poll[2] + 1 < cache[i][j - 1]) {
                    cache[i][j - 1] = poll[2] + 1;
                    heap.add(new int[] {i, j - 1, poll[2] + 1});
                }
            }
            if (up) {
                if (i - 1 >= 0 && poll[2] + 1 < cache[i - 1][j]) {
                    cache[i - 1][j] = poll[2] + 1;
                    heap.add(new int[] {i - 1, j, poll[2] + 1});
                }
            }
        }
        return -1;
    }
}
