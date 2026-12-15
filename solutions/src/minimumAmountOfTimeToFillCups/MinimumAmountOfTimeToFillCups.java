package minimumAmountOfTimeToFillCups;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MinimumAmountOfTimeToFillCups {
    public int fillCups(int[] amount) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 0; i < amount.length; i++) {
            if (amount[i] > 0) {
                heap.add(amount[i]);
            }
        }
        int ans = 0;
        while (!heap.isEmpty()) {
            if (heap.size() >= 2) {
                int a = heap.poll();
                int b = heap.poll();
                a--;
                b--;
                if (a > 0) {
                    heap.add(a);
                }
                if (b > 0) {
                    heap.add(b);
                }
            } else {
                int a = heap.poll();
                a--;
                if (a > 0) {
                    heap.add(a);
                }
            }
            ans++;
        }
        return ans;
    }
}
