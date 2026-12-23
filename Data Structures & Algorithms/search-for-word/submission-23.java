
class Solution {

private final static char FLAG = '#';

public boolean exist(char[][] board, String word) {


	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {

			if (this.dfs(board, word, 0, row, col)) {
				return true;
			}
	
		}
	}
	return false;
}

// board = [
//   ["#","#","C","D"],
//   ["S","A","A","T"],
//   ["A","C","A","E"]
// ],
// word = "ABA" col=0, row=0 index = 1
// 	 ^
// 	012


private boolean dfs(char[][] board, String word, int index, int row, int col) {
	if (index >= word.length()) {
		return true;
	}

	if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}
	if (board[row][col] != word.charAt(index)) {
		return false;
	}
	
	board[row][col] = FLAG;
	boolean result = dfs(board, word, index + 1, row + 1, col) ||
			dfs(board, word, index + 1, row - 1, col) ||
			dfs(board, word, index + 1, row, col + 1) ||
			dfs(board, word, index + 1, row, col - 1);
	
	board[row][col] = word.charAt(index);
	return result;	
}
}
