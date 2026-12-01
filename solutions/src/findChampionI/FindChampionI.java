package findChampionI;

public class FindChampionI {
    public int findChampion(int[][] grid) {
        int a = 0;
        int c = 0;
        for (int i = 0; i < grid[0].length; i++) {
            if (grid[0][i] == 1) {
                c++;
            }
        }
        for (int i = 1; i < grid.length; i++) {
            int d = 0;
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    d++;
                }
            }
            if (d > c) {
                c = d;
                a = i;
            }
        }
        return a;
    }
}
