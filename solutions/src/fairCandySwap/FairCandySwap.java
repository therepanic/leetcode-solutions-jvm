package fairCandySwap;

public class FairCandySwap {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int a = 0;
        int b = 0;
        for (int i = 0; i < aliceSizes.length; i++) {
            a += aliceSizes[i];
        }
        for (int i = 0; i < bobSizes.length; i++) {
            b += bobSizes[i];
        }
        int d = (b - a) / 2;
        for (int x : aliceSizes) {
            for (int y : bobSizes) {
                if (y == x + d) {
                    return new int[] {x, y};
                }
            }
        }
        return null;
    }
}
