package selfDividingNumbers;

import java.util.ArrayList;
import java.util.List;

public class SelfDividingNumbers {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            int a = i;
            boolean ok = true;
            while (a != 0) {
                int e = a % 10;
                a /= 10;
                if (e == 0 || i % e != 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                ans.add(i);
            }
        }
        return ans;
    }
}
