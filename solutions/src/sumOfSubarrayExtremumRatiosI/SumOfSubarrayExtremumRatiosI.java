package sumOfSubarrayExtremumRatiosI;

public class SumOfSubarrayExtremumRatiosI {
    public double extremumRatioSum(int[] nums) {
        double a = 0;
        for (int i = 0; i < nums.length; i++) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for (int j = i; j < nums.length; j++) {
                min = Math.min(nums[j], min);
                max = Math.max(max, nums[j]);
                a += (double) max / min;
            }
        }
        return a;
    }
}
