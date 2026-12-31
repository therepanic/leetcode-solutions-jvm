package minimumCostToReachEveryPosition;

public class MinimumCostToReachEveryPosition {
    public int[] minCosts(int[] cost) {
        int[] a = new int[cost.length];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < cost.length; i++) {
            min = Math.min(cost[i], min);
            a[i] = min;
        }
        return a;
    }
}
