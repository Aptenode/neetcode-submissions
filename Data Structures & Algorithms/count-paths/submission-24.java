class Solution {

/*

I'm thinking of DP with Top down approach. We are going to use dfs to move and find all the path. We start a the first cell.
We check first that we are not out of scope, if we are we stop the path. We check if we reached the last cell. If we are we return 1. And so we move from to explore the other path. We are going to use a memoizing cache to avoid compute two time the same node. Reducing time complexity from O(2^(m*n)) where m and s are the size of the grid. Reducing to time: O(m*n)



time: O(m*n) where m and s are the size of the grid. We are going to run on each once.
space: O(m*n) we are goingt o store the computed value in a cache of the size of the grid.


*/


private final static int VALIDE = 1;
private final static int INVALIDE = 0;
private final static int[][] DIRECTIONS = {{1,0},{0,1}};

public int uniquePaths(int m, int n) {
	final int ROW = m;
	final int COL = n;

	int[][] dp = new int[ROW][COL];

	dp[0][0] = 1;

	for(int row = 0; row < ROW; row++) {
		for(int col = 0; col < COL; col++) {
			if(row == 0 && col == 0) {
				continue;
			}

			int previousLeft = 0;
			if(col - 1 >= 0) {
				previousLeft = dp[row][col - 1];
			}

			int previousTop = 0;
			if(row - 1 >= 0) {
				previousTop = dp[row - 1][col];
			}

			dp[row][col] = previousLeft + previousTop;
		}
	}


	return dp[ROW - 1][COL - 1];
}


/*



S  0  0

0  0  0

0  0  E


6  3  1

3  2  1

1  1  1


*/

private int dfs(int rowLimit, int colLimit, int row, int col, int[][] cache) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit) {
		return INVALIDE;
	}

	if(row == rowLimit - 1 && col == colLimit - 1) {
		return VALIDE;
	}

	if(cache[row][col] != INVALIDE) {
		return cache[row][col];
	}


	int nbPath = 0;
	for(int[] direction: DIRECTIONS) {
		nbPath += this.dfs(rowLimit, colLimit, row + direction[0], col + direction[1], cache);
	}

	cache[row][col] = nbPath;
	return cache[row][col];
}

}
