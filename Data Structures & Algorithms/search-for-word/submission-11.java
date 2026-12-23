class Solution {
    public boolean exist(char[][] board, String word) {
        
        boolean[][] visited = new boolean[5][5];
        
        
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                char cell = board[row][col];
                if (this.dfs(board, row, col, 0, word, visited)) {
                    return true;
                }
            }

        }
        return false;
    }

    private boolean dfs(char[][] board, int row, int col, int wordIndex, String word, boolean[][] visited ) {
        if (wordIndex == word.length()) {
            return true;
        }
        
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length ) {
            return false;
        }

        if (visited[row][col] == true) {
            return false;
        }

        if (word.charAt(wordIndex) != board[row][col]) {
            return false;
        }

        visited[row][col] = true;
        
        boolean one = this.dfs(board, row + 1, col, wordIndex + 1, word, visited);
        boolean two = this.dfs(board, row - 1, col, wordIndex + 1, word, visited);
        boolean three = this.dfs(board, row, col + 1, wordIndex + 1, word, visited);
        boolean four = this.dfs(board, row, col - 1, wordIndex + 1, word, visited);

        visited[row][col] = false;
        return one || two || three || four;
    }
}
