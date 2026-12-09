package findTheWidthOfColumnsOfAGrid;

public class FindTheWidthOfColumnsOfAGrid {
    public int[] findColumnWidth(int[][] grid) {
        int[] ans = new int[grid[0].length];
        for (int i = 0; i < grid[0].length; i++) {
            int max = 0;
            for (int j = 0; j < grid.length; j++) {
                int a = grid[j][i];
                int c = a < 0 ? 1 : 0;
                while (a != 0) {
                    c++;
                    a /= 10;
                }
                max = Math.max(max, c);
            }
            ans[i] = max;
        }
        return ans;
    }
}
