package setMismatch;

import java.util.HashSet;
import java.util.Set;

public class SetMismatch {
    public int[] findErrorNums(int[] nums) {
        Set<Integer> exist = new HashSet<>();
        int v = -1;
        for (int i = 0; i < nums.length; i++) {
            if (!exist.add(nums[i])) {
                v = nums[i];
            }
        }
        for (int i = 1; i <= nums.length; i++) {
            if (!exist.contains(i)) {
                return new int[] {v, i};
            }
        }
        return null;
    }
}
