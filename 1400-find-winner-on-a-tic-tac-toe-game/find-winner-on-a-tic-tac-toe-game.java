class Solution {
    public String tictactoe(int[][] moves) {

        char[] board = new char[9];

        int[][] win = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6}
        };

        char player = 'A';

        for (int[] move : moves) {

            int pos = move[0] * 3 + move[1];

            board[pos] = player;

            for (int[] w : win) {

                if (board[w[0]] == player &&
                    board[w[1]] == player &&
                    board[w[2]] == player) {

                    return String.valueOf(player);
                }
            }

            player = (player == 'A') ? 'B' : 'A';
        }

        return moves.length == 9 ? "Draw" : "Pending";
    }
}