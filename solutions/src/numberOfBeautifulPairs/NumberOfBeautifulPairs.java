package numberOfBeautifulPairs;

public class NumberOfBeautifulPairs {
    public int countBeautifulPairs(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];
            while (a / 10 != 0) {
                a /= 10;
            }
            for (int j = i + 1; j < nums.length; j++) {
                int b = nums[j] % 10;
                if (gcd(a, b) == 1) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
