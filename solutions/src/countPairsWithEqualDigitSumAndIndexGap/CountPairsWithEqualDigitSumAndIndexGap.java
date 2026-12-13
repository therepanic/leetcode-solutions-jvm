package countPairsWithEqualDigitSumAndIndexGap;

import java.util.HashMap;
import java.util.Map;

public class CountPairsWithEqualDigitSumAndIndexGap {
    public long countPairs(int[] nums, int d) {
        int[] e = new int[nums.length];
        long ans = 0;
        Map<Integer, Integer> count = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int b = nums[i];
            while (b != 0) {
                e[i] += b % 10;
                b /= 10;
            }
        }
        for (int i = d; i < nums.length; i++) {
            count.put(e[i - d], count.getOrDefault(e[i - d], 0) + 1);
            ans += count.getOrDefault(e[i], 0);
        }
        return ans;
    }
}
