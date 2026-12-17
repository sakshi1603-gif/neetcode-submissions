class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if(board[i][j] == '.'){
                    continue;
                }
                String s1 = board[i][j]+"belongs to row " + i;
                String s2 = board[i][j]+"belongs to col " + j;
                int box = (i / 3) * 3 + (j / 3);
                String s3 = board[i][j]+"belongs to box " + box;
                if (!set.add(s1)||!set.add(s2)||!set.add(s3)) {
                    return false;
                }
            }
        }
        return true;
    }
}
