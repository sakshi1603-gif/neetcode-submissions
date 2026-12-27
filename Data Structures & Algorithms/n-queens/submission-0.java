class Solution {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        List<String> temp = new ArrayList<>();
        backtracking(temp, n, 0);
        return ans;
    }

    public void backtracking(List<String> temp, int n, int row) {

        if (row == n) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int col = 0; col < n; col++) {

            if (checkIsSafe(temp, row, col, n)) {

                StringBuilder str = new StringBuilder();

                for (int j = 0; j < n; j++) {
                    if (j == col) {
                        str.append('Q');
                    } else {
                        str.append('.');
                    }
                }

                temp.add(str.toString());

                backtracking(temp, n, row + 1);

                // Backtrack
                temp.remove(temp.size() - 1);
            }
        }
    }

    public boolean checkIsSafe(List<String> temp, int row, int col, int n) {

        // Check same column in previous rows
        for (int i = 0; i < row; i++) {
            if (temp.get(i).charAt(col) == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (temp.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (temp.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        return true;
    }
}