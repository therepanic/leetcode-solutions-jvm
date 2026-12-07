package minimumNumberOfFoodBucketsToFeedTheHamsters;

public class MinimumNumberOfFoodBucketsToFeedTheHamsters {
    public int minimumBuckets(String hamsters) {
        char[] hams = hamsters.toCharArray();
        int buckets = 0;
        for (int i = 0; i < hamsters.length(); i++) {
            char ch = hams[i];
            if (ch != 'H') continue;
            if (i < hamsters.length() - 1 && hams[i + 1] == '.') {
                buckets++;
                i += 2;
            } else if (i > 0 && hams[i - 1] == '.') {
                buckets++;
            } else {
                return -1;
            }
        }
        return buckets;
    }
}
