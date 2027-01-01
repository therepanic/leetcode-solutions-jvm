package partitionToKEqualSumSubsets;

import java.util.Arrays;

public class PartitionToKEqualSumSubsets {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if (sum % k != 0) {
            return false;
        }
        Arrays.sort(nums);
        return helper(nums.length - 1, nums, 0, sum / k, k, new boolean[nums.length]);
    }

    public boolean helper(int it, int[] nums, long sum, long need, int k, boolean[] checked) {
        if (k == 1) {
            return true;
        }
        if (sum == need) {
            return helper(nums.length - 1, nums, 0, need, k - 1, checked);
        }
        for (int i = it; i >= 0; i--) {
            if (checked[i] || sum + nums[i] > need) {
                continue;
            }
            if (i < it && nums[i] == nums[i + 1] && !checked[i + 1]) {
                continue;
            }
            checked[i] = true;
            if (helper(i - 1, nums, sum + nums[i], need, k, checked)) {
                return true;
            }
            checked[i] = false;
            if (sum == 0) {
                return false;
            }
        }
        return false;
    }

}
