class Solution {
/*
The best approach can be to run through the grid to define the start point/cell. and from each start point we compare the cell char with the word's index value that we make run. And so recursively we move in 4D in the grid until the cell char is equal to the value behind the pointer, corresponding of each letter of the word.

time: O(n * m + 4^L) where L is the length of the word that we looking for, and n and m are the width and height of the grid. Because we are not running through the same cell we can Simplify the notation  by O(n * m + 3^L)

space: O(L) we are going to have in the call stack L call corresponding to the length of the word that we are looking for.

*/


private final static char VISITED = '#';
private final static int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};

public boolean exist(char[][] board, String word) {

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			if(this.dfs(board, row, col, word, 0)) {
				return true;
			}
		}
	}
   	return false;
}


/*
ABA
BBC

B A C
      ^
0 1 2


*/



private boolean dfs(char[][] board, int row, int col, String word, int index) {
	if(index == word.length()) {
		return true;
	}


	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}

	char cell = board[row][col];

	if(cell != word.charAt(index)) {
		return false;
	}

	board[row][col] = VISITED;

	for(int[] direction: DIRECTIONS) {
		if(this.dfs(board, row + direction[0], col + direction[1], word, index + 1)) {
			return true;
		}
	}		
	
	board[row][col] = cell;
	
	return false;
}

}






