package countSubarraysWithExactlyTwoEqualEndpoints;

import java.util.HashMap;
import java.util.Map;

public class CountSubarraysWithExactlyTwoEqualEndpoints {
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> c = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            c.put(nums[i], c.getOrDefault(nums[i], 0) + 1);
        }
        int a = 0;
        for (int v : c.values()) {
            a += v - 1;
        }
        return a;
    }
}
