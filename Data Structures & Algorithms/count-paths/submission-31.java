class Solution {

/*

time: O(n*m) where n is the width and m is the heigth of the matrix
space: O(n*m)



      .   .   .

      .   .   X

*/

private final static int[][] DIRECTIONS = {{0,1},{1,0}};
private final static int VALIDE = 1;
private final static int INVALIDE = -1;

public int uniquePaths(int m, int n) {
	final int ROW = m;
	final int COL = n;
	int[][] cache = new int[ROW][COL];

	return this.dfs(0, 0, ROW, COL, cache);   
}

/*

      S   .   .

      .   .   X


      3   2   1

      1   1   0


*/

private int dfs(int row, int col, int rowLimit, int colLimit, int[][] cache) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit) {
		return INVALIDE;
	}

	if(row == rowLimit - 1 && col == colLimit - 1) {
		return VALIDE;
	}
		
	if(cache[row][col] != 0) {
		return cache[row][col];
	}
	
	int result = 0;

	for(int[] direction: DIRECTIONS) {
		int tmp = this.dfs(row + direction[0], col + direction[1], rowLimit, colLimit, cache);
		if(tmp != INVALIDE) {
			result += tmp;
		}	
	}

	cache[row][col] = result;

	return cache[row][col];
}

}
