
class Solution {
private final static Character VISITED = '#'; 

public boolean exist(char[][] board, String word) {

	for(int row=0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			if (this.dfs(board, row, col, word, 0)) {
				return true;
			}
		}
	}

	return false;
}


//A,B  
//C,A
//word= A C A
//      ^
//      0 1 2
	
private boolean dfs(char[][] board, int row, int col, String word, int index) {
	if (index == word.length()) {
		return true;
	}

	if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}
	char c = board[row][col];

	if (c == VISITED) {
		return false;
	}

	if (c != word.charAt(index)) {
		return false;
	}

	board[row][col] = VISITED;

	boolean result = this.dfs(board, row + 1, col, word, index + 1) ||
	this.dfs(board, row - 1, col, word, index + 1)||
	this.dfs(board, row, col + 1, word, index + 1)||
	this.dfs(board, row, col - 1, word, index + 1);

	board[row][col] = c;

	return result;
}

}
