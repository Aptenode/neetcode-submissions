class Solution {

/*
time: O(n*m*3^s)
space: O(n*m)


*/


private final boolean VALIDE = true;
private final boolean INVALIDE = false;
private final char VISITED = '#';

private final int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};

public boolean exist(char[][] board, String word) {
 	for(int row = 0; row < board.length; row++) {
	 	for(int col = 0; col < board[row].length; col++) {
			if(this.dfs(board, row, col, word, 0) == VALIDE) {
				return VALIDE;
			}
		}
	}

	return INVALIDE;
}

/*
"ABA"
  ^
board = [
  ["#","#"]
  ["C","#"]
],

*/

private boolean dfs(char[][] board, int row, int col, String word, int index) {
	if(index == word.length()) {
		return VALIDE;
	}

	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return INVALIDE;
	}

	char cell = board[row][col];

	if(cell != word.charAt(index)) {
		return INVALIDE;
	}

	board[row][col] = VISITED;

	for(int[] direction: DIRECTIONS) {
		if(this.dfs(board, row + direction[0], col + direction[1], word, index + 1) == VALIDE) {
			return VALIDE;
		}
	}

	board[row][col] = cell;
	return INVALIDE;

}

}
