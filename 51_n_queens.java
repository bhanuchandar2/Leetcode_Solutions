class Solution {

    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        List<List<String>> ans = new ArrayList<>();

        solve(0, board, ans);

        return ans;
    }

    public static void solve(int col, char[][] board,
                             List<List<String>> ans) {

        // All columns have been filled
        if (col == board.length) {

            List<String> temp = new ArrayList<>();

            for (int i = 0; i < board.length; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Try placing queen in every row of current column
        for (int row = 0; row < board.length; row++) {

            if (isSafe(row, col, board)) {

                board[row][col] = 'Q';

                solve(col + 1, board, ans);

                // Backtracking
                board[row][col] = '.';
            }
        }
    }

    public static boolean isSafe(int row, int col,
                                 char[][] board) {

        // Check same row on left side
        for (int j = col - 1; j >= 0; j--) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check lower-left diagonal
        for (int i = row + 1, j = col - 1;
             i < board.length && j >= 0; i++, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }
}