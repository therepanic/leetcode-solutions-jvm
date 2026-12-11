package timeNeededToReceiveCandy;

public class TimeNeededToReceiveCandy {
    public int candyDistribution(int numAdults, int numChildren) {
        int i = 0;
        int d = Math.min(numAdults, 4);
        numAdults -= d;
        numChildren -= 8 + (4 - d);
        while (numChildren >= 0) {
            i += 5;
            d = Math.min(numAdults, 4);
            numAdults -= d;
            numChildren -= 8 + (4 - d);
        }
        return i;
    }
}
