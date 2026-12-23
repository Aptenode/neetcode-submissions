class Solution {

/*
I'm thinking of graph, and so using DFS to move in the matrice. I'm thinking of using an array for register all the visited cell of one path.
With backtracking i'm gonna remove a visited cell from one path to another.
So with nested loop, we are going to defined the start point and with recursivity we are going to explore each path.

If we find the word, we can stop the process.

time: O(n*m*3^s) where n and m are the size of the matrice, and s is the length of the word. because we can go to time on the same cell we have 3 directions and not 4 (instead for the start point).

space: O(n*m 
+ s) for the visited cell that we are going to store in an array of the size of the matrice. and s that is going to be the number of call in the stack because of the recursion.

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;
private final static char VISITED = '#';
private final static int[][] DIRECTIONS = {{0, 1},{0, -1},{1, 0},{-1, 0}};


public boolean exist(char[][] board, String word) {

	final int ROW = board.length;
	final int COL = board[0].length;

	for(int row = 0; row < ROW; row++) {
		for(int col = 0; col < COL; col++) {
			if(this.dfs(board, row, col, word, 0) == VALIDE) {
				return true;
			}
	
		}
	}

	return false;
}



/*
board = [
  ["#","B"],
  ["S","S"],
 ],

word = "ABA"
            ^

*/

private int dfs(char[][] board, int row, int col,  String word, int index) {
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


	for(int[] direction : DIRECTIONS) {
		if(this.dfs(board, row + direction[0], col + direction[1], word, index + 1) == VALIDE) {
			return VALIDE;
		}
	}

	board[row][col] = cell;

	return INVALIDE;
}


}