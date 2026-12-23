class Solution {

/*
I'm thinking of running through my grid, and for each cell, compare it to an index run through my word. And so through a DFS with backtracking, i'm gonna try to find the word in the grid.

time: O(n*m * 4^l) where n and m is the width and height of the grid, and l the length of the word. In practice, it's impossible to run through 4 directions (we are goin to stop running two time on a cell)for each cell so it's O(n*m * 4^l).
space: O(L) i'm gonna only have the heigh of the tree, because of the dfs generating call in the call stack corresponding of the length of the word that we are looking for. O(h) => O(l)

*/


/*

CAB
^
012

CA
CB

*/

private final static char VISITED = '#';
private final static int[][] DIRECTIONS = {{1,0}, {-1,0},{0,1},{0,-1}};

public boolean exist(char[][] board, String word) {

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			if(this.dfs(board, word, 0, row, col)) {
				return true;
			}
		}
	}

	return false;
}

/*

CAT
   ^
0123

AB#D
SA##
ACAE

*/

private boolean dfs(char[][] board, String word, int index, int row, int col) {
	if(index == word.length()) {
		return true;
	}
	
	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}

	char cell = board[row][col];
	if(word.charAt(index) != cell) {
		return false;
	}

	board[row][col] = VISITED;

	for(int[] direction: DIRECTIONS) {
		if(this.dfs(board, word, index + 1, row + direction[0], col + direction[1])) {
			return true;
		}
	}

	board[row][col] = cell;

	return false;
}

}



















