package countTheNumberOfIncremovableSubarraysI;

import java.util.ArrayList;
import java.util.List;

public class CountTheNumberOfIncremovableSubarraysI {
    public int incremovableSubarrayCount(int[] nums) {
        int c = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                List<Integer> sub = new ArrayList<>();
                for (int k = 0; k < nums.length; k++) {
                    if (k >= i && k <= j) {
                        continue;
                    } else {
                        sub.add(nums[k]);
                    }
                }
                boolean ok = true;
                for (int k = 1; k < sub.size(); k++) {
                    if (sub.get(k) <= sub.get(k - 1)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    c++;
                }
            }
        }
        return c;
    }
}
