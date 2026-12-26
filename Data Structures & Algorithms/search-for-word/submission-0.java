class Solution {

    public boolean exist(char[][] board, String word) {

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){

                if(backtracking(0, i, j, board, word)){
                    return true;
                }

            }
        }

        return false;
    }

    public boolean backtracking(int widx, int i, int j,
                                char[][] board, String word){

        // Base case
        if(widx == word.length()){
            return true;
        }

        // Boundary checking
        if(i < 0 || j < 0 ||
           i >= board.length || j >= board[0].length){
            return false;
        }

        // Character mismatch
        if(board[i][j] != word.charAt(widx)){
            return false;
        }

        // Mark visited
        char temp = board[i][j];
        board[i][j] = '#';

        // Explore four directions
        boolean top = backtracking(widx+1, i-1, j, board, word);

        boolean bottom = backtracking(widx+1, i+1, j, board, word);

        boolean left = backtracking(widx+1, i, j-1, board, word);

        boolean right = backtracking(widx+1, i, j+1, board, word);

        // Backtrack
        board[i][j] = temp;

        return top || bottom || left || right;
    }
}