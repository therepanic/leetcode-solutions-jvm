package countValidKDistanceStrings;

public class CountValidKDistanceStrings {
    public int countValidStrings(int n, int k) {
        long a = 1;
        int it;
        for (it = 0; it < k; it++) {
            a = (a * 26) % 1_000_000_007;
        }
        while (it < n) {
            a = (a * 25) % 1_000_000_007;
            it++;
        }
        return (int) (a % 1_000_000_007);
    }
}
