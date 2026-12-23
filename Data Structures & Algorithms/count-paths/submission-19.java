class Solution {

/*
 I'm thinking about DP, and the first approach is doing it with Top down. Recursively, we are going to find each path and so return 1 when we find one. With a memoizing cache we can store the compute of each node avoiding us to do two time the compute.

time: O(m * n) where m is the width and n is the heigh, we are going to run though all the matrice once.
space: O(m * n) it's the size of the matrice as height of the tree as nb call in the call stack.


*/


private final static int INVALIDE = -1;
private final static int VALIDE = 1;
private final static int[][] DIRECTIONS = {{0, 1},{1, 0}};

public int uniquePaths(int m, int n) {

	final int ROW = m;
	final int COL = n;

	int[][] cache = new int[ROW][COL];

	return this.dfs(ROW, COL, 0, 0, cache);
}


/*

  S X X  0

  X X E  1

  0 1 2


  6 3 1

  3 2 1

  1 1 1


*/

private int dfs(int rowLimit, int colLimit, int row, int col, int[][] cache) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit) {
		return INVALIDE;
	}

	if(row == rowLimit - 1 && col == colLimit - 1) {
		return VALIDE;
	}

	if(cache[row][col] != 0) {
		return cache[row][col];
	}
	int nbPath = 0;
	for(int[] direction: DIRECTIONS) {
		int path = this.dfs(rowLimit, colLimit, row + direction[0], col + direction[1], cache);

		if(path != INVALIDE) {
			nbPath += path;
		}
	}

	cache[row][col] = nbPath;

	return cache[row][col];
}

}