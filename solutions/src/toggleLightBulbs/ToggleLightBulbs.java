package toggleLightBulbs;

import java.util.ArrayList;
import java.util.List;

public class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] a = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++) {
            a[bulbs.get(i)] = !a[bulbs.get(i)];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            if (a[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
