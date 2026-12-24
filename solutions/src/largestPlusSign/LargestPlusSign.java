package largestPlusSign;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class LargestPlusSign {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        if (mines.length == n * n) {
            return 0;
        }
        List<TreeSet<Integer>> a = new ArrayList<>();
        List<TreeSet<Integer>> b = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new TreeSet<>(List.of(-1, n)));
            b.add(new TreeSet<>(List.of(-1, n)));
        }
        for (int[] v : mines) {
            a.get(v[0]).add(v[1]);
            b.get(v[1]).add(v[0]);
        }
        int ans = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans = Math.max(ans,
                        Math.min(
                                Math.min(j - a.get(i).floor(j),
                                        a.get(i).ceiling(j) - j),
                                Math.min(i - b.get(j).floor(i),
                                        b.get(j).ceiling(i) - i)
                        )
                );
            }
        }
        return ans;
    }
}
