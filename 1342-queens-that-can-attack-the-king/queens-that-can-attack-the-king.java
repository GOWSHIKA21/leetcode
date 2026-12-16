class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> result = new ArrayList<>();

        boolean[][] board = new boolean[8][8];

        for (int[] queen : queens) {
            board[queen[0]][queen[1]] = true;
        }

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1},
            {-1, -1},
            {-1, 1},
            {1, -1},
            {1, 1}
        };

        for (int[] dir : directions) {
            int r = king[0] + dir[0];
            int c = king[1] + dir[1];

            while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                if (board[r][c]) {
                    result.add(Arrays.asList(r, c));
                    break;
                }

                r += dir[0];
                c += dir[1];
            }
        }

        return result;
    }
}