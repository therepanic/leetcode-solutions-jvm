package maximumReachableLevel;

public class MaximumReachableLevel {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 100 && ((x < 70 && t - fastRate >= 0) || (x >= 70 && t - slowRate >= 0))) {
            if (x >= 70 && t - slowRate >= 0) {
                t -= slowRate;
                x++;
            } else if (x < 70 && t - fastRate >= 0) {
                t -= fastRate;
                x++;
            }
        }
        return x;
    }
}
