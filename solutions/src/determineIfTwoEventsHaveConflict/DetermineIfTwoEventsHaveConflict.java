package determineIfTwoEventsHaveConflict;

public class DetermineIfTwoEventsHaveConflict {
    public boolean haveConflict(String[] event1, String[] event2) {
        int a = Integer.parseInt(event1[0].split(":")[0]) * 60 + Integer.parseInt(event1[0].split(":")[1]);
        int b = Integer.parseInt(event1[1].split(":")[0]) * 60 + Integer.parseInt(event1[1].split(":")[1]);

        int c = Integer.parseInt(event2[0].split(":")[0]) * 60 + Integer.parseInt(event2[0].split(":")[1]);
        int d = Integer.parseInt(event2[1].split(":")[0]) * 60 + Integer.parseInt(event2[1].split(":")[1]);
        if (c >= a && c <= b || d >= a && d <= b) {
            return true;
        }
        return a >= c && a <= d || b >= c && b <= d;
    }
}
