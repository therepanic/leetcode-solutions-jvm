package findTheNumberOfWinningPlayers;

public class FindTheNumberOfWinningPlayers {
    public int winningPlayerCount(int n, int[][] pick) {
        int[][] a = new int[n][11];
        for (int i = 0; i < pick.length; i++) {
            a[pick[i][0]][pick[i][1]]++;
        }
        int most = 0;
        for (int i = 0; i < n; i++) {
            int m = 0;
            for (int j = 0; j < 11; j++) {
                m = Math.max(a[i][j], m);
            }
            if (m >= i + 1) {
                most++;
            }
        }
        return most;
    }
}
