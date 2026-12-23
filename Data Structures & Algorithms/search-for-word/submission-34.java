class Solution {

/*

I'm thinking of running through the grid, and recursively with an index, trying to find a right start point and run through 4D in the grid and comparing each cell with a char of the string. If there is match i'm gonna return true


time: O(n*m + 3^L), where n and m are the width and the height of the grid. For each cell i'm gonna mouve in 4D (in fact 3D beacause we are not going to visit the same cell from the same path two time). So it's going to be O(n*m + 3^L) where L is the length of the word in input.

space: O(L), i'm going to recusively in worst case, have the length of the word as number of call in the call stack. I'm not using additional complex structur.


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

A B A
      ^
0 1 2 3

#,#
C,#



*/

private boolean dfs(char[][] board, int row, int col, String word, int index) {
	if(index == word.length()) {
		return true;
	}

	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}

	char cell = board[row][col];
	
	if(cell == VISITED) {
		return false;
	}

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







