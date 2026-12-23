class Solution {
    public void gameOfLife(int[][] board) {

        int r = board.length;
        int c = board[0].length;

        int[][] res = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                int count = 0;

                for (int x = i - 1; x <= i + 1; x++) {
                    for (int y = j - 1; y <= j + 1; y++) {

                        if (x >= 0 && x < r &&
                            y >= 0 && y < c &&
                            !(x == i && y == j)) {

                            count += board[x][y];
                        }
                    }
                }

                if (count == 3 ||
                    (board[i][j] == 1 && count == 2)) {

                    res[i][j] = 1;
                }
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                board[i][j] = res[i][j];
            }
        }
    }
}