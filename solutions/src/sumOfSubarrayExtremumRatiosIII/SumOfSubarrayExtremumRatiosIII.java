package sumOfSubarrayExtremumRatiosIII;

public class SumOfSubarrayExtremumRatiosIII {
    public long extremumRatioSum(int[] nums) {
        long sum = 0;
        int c = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                sum += ((long) c * (c + 1)) / 2;
                c = 0;
            }
            c++;
        }
        sum += ((long) c * (c + 1)) / 2;
        return sum;
    }
}
