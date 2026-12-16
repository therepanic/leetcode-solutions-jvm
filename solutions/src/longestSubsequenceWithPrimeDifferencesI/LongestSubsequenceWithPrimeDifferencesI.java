package longestSubsequenceWithPrimeDifferencesI;

public class LongestSubsequenceWithPrimeDifferencesI {
    public int longestGoodSubsequence(int[] nums) {
        int a = nums.length / 2;
        if (nums.length % 2 != 0) {
            a++;
        }
        return a;
    }
}
