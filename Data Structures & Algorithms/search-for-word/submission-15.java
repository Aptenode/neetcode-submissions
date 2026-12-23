class Solution {
    public boolean exist(char[][] board, String word) {        
        
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                char cell = board[row][col];
                if (this.dfs(board, row, col, 0, word)) {
                    return true;
                }
            }

        }
        return false;
    }

    private boolean dfs(char[][] board, int row, int col, int wordIndex, String word) {
        if (wordIndex == word.length()) {
            return true;
        }
        
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length ) {
            return false;
        }

        if (board[row][col] == '#') {
            return false;
        }

        if (word.charAt(wordIndex) != board[row][col]) {
            return false;
        }

        board[row][col] = '#';
        
        boolean result = (this.dfs(board, row + 1, col, wordIndex + 1, word) ||
        this.dfs(board, row - 1, col, wordIndex + 1, word) ||
        this.dfs(board, row, col + 1, wordIndex + 1, word)||
        this.dfs(board, row, col - 1, wordIndex + 1, word));

        board[row][col] = word.charAt(wordIndex);
        return result;
    }
}
