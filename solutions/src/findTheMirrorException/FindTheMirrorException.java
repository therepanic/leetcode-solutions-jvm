package findTheMirrorException;

import java.util.HashSet;
import java.util.Set;

public class FindTheMirrorException {
    public int findMirrorException(int[] nums) {
        Set<Integer> a = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            a.add(nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            int b = nums[i];
            int c = 0;
            while (b != 0) {
                c *= 10;
                c += b % 10;
                b /= 10;
            }
            if (!a.contains(c)) {
                return nums[i];
            }
        }
        return -1;
    }
}
