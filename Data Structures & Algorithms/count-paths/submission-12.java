class Solution {


/*

B X X
X X X
X X E


1 1 1  0

1 2 3  1

1 3 0  2

0 1 2

*/


public int uniquePaths(int m, int n) {
	final int ROW_LIMIT = m;
	final int COL_LIMIT = n;

	int[][] dp = new int[ROW_LIMIT][COL_LIMIT];

	dp[0][0] = 1;

	for(int row = 0; row < ROW_LIMIT; row++) {
		for(int col = 0; col < COL_LIMIT; col++) {
            if(row == 0 && col == 0) {
                continue;
            }
			int previousTop = 0;
			if(row - 1 >= 0) {
				previousTop = dp[row - 1][col];				
			}

			int previousLeft = 0;
			if(col - 1 >= 0) {
				previousLeft = dp[row][col - 1];				
			}

			dp[row][col] = previousTop + previousLeft; 
		}
	}
	return dp[ROW_LIMIT - 1][COL_LIMIT - 1];
}

}















