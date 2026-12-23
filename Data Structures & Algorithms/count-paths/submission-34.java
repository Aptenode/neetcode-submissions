class Solution {

/*     
    time: O(m*n)
    space: O(m*n)
 
 s...
 ...e

*/

private final int INVALIDE = 0;
private final int VALIDE = 1;
private final int[][] DIRECTIONS = {{0,1},{1,0}};


public int uniquePaths(int m, int n) {
	Integer[][] dp = new Integer[m][n];

	return dfs(0,0, m, n, dp);

}

/*
 
 1111
 4321


*/

private int dfs(int row, int col, int rowLimit, int colLimit, Integer[][] dp) {
	if(row == rowLimit - 1 && col == colLimit - 1) {
		return VALIDE;
	}

	if(row >= rowLimit || col >= colLimit) {
		return INVALIDE;
	}

	if(dp[row][col] != null) {
		return dp[row][col];
	}

	int nbPath = 0;

	for(int[] direction: DIRECTIONS) {
		nbPath += dfs(row  + direction[0], col + direction[1], rowLimit, colLimit, dp);	
	}
	

	dp[row][col] = nbPath;

	return dp[row][col];

}
}
