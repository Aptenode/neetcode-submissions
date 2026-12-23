class Solution {


/*
I'm thinking of DP, and so the top down approach, we can resolve this by creating the decision tree with a memoizing cache to try the differente possibilities. And so with the cache compute only on time each node. But we are going to use the callstack because of the recursivity so we can have an potentialstack overflow error.

To avoid that we can use an iterative way to resolve it with Bottom up approach and still a memoizing cache.
We are going to set the first cell a the top left corner to one, and each time we are going to move to the matrice, with right or Bottom move. eac cell we are going to get the previous left or top and if it's not out of scope we are going to sum them and continue. and so when we are going to reach the destination we are going to have the number of path possible.

time: O(m * n) where m is the width and n the height. we are going to run through each cell once.

space: O(m * n) whe are going to store in cache the size of the matrice.

*/


/*




   S  X  X   0

   X  X  X   1 

   X  X  E   2

   0  1  2



   1  1  1   0

   1  2  3   1 

   1  3  6   2

   0  1  2




*/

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

    	return dp[ROW - 1][COL - 1];
}
}











