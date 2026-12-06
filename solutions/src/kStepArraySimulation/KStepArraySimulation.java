package kStepArraySimulation;

public class KStepArraySimulation {
    public int[] simulateArray(int[] NUMS, int k) {
        int[] nums = null;
        for (int i = 0; i < k; i++) {
            nums = NUMS.clone();
            for (int j = 0; j < nums.length; j++) {
                if (j > 0 && nums[j] > nums[j - 1]) {
                    NUMS[j]++;
                }
                if (j < nums.length - 1 && nums[j] <= nums[j + 1]) {
                    NUMS[j]--;
                }
            }
        }
        return NUMS;
    }
}
