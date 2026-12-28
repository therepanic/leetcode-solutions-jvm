package permutationDifferenceBetweenTwoStringsII;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class PermutationDifferenceBetweenTwoStringsII {
    public long findPermutationDifference(String s, String t) {
        List<ArrayDeque<Integer>> all = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            all.add(new ArrayDeque<>());
        }
        for (int i = 0; i < t.length(); i++) {
            all.get(t.charAt(i) - 'a').add(i);
        }
        long ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int j = all.get(s.charAt(i) - 'a').pollFirst();
            ans += Math.abs(i - j);
        }
        return ans;
    }
}
