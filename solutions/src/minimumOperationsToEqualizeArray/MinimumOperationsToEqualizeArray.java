package minimumOperationsToEqualizeArray;

public class MinimumOperationsToEqualizeArray {
    public int minOperations(int[] nums) {
        int c = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[0]) {
                c++;
            }
        }
        return c < nums.length ? 1 : 0;
    }
}
