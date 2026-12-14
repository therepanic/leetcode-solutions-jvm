package findWinnerOnATicTacToeGame;

public class FindWinnerOnATicTacToeGame {
    public String tictactoe(int[][] MOVES) {
        int[][] moves = new int[3][3];
        for (int i = 0; i < MOVES.length; i++) {
            if (i % 2 == 0) {
                moves[MOVES[i][0]][MOVES[i][1]] = 1;
            } else {
                moves[MOVES[i][0]][MOVES[i][1]] = -1;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (moves[i][0] == moves[i][1] && moves[i][0] == moves[i][2]) {
                if (moves[i][0] == 1) {
                    return "A";
                } else if (moves[i][0] == -1) {
                    return "B";
                }
            }
            if (moves[0][i] == moves[1][i] && moves[0][i] == moves[2][i]) {
                if (moves[0][i] == 1) {
                    return "A";
                } else if (moves[0][i] == -1) {
                    return "B";
                }
            }
        }
        if (moves[0][0] != 0 && moves[0][0] == moves[1][1] && moves[0][0] == moves[2][2]) {
            return moves[0][0] == 1 ? "A" : "B";
        }
        if (moves[2][0] != 0 && moves[2][0] == moves[1][1] && moves[2][0] == moves[0][2]) {
            return moves[2][0] == 1 ? "A" : "B";
        }
        return MOVES.length == 9 ? "Draw" : "Pending";
    }
}
