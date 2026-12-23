class Solution {

/*
I know it's DP 2D challenge because of the category on neetcode. I'm thinking of using top down approach with recursivity.
I'm thinking of Moving in 2 D in the grid only to right or the Bottom and try all the combinaison. Use a Set to register the path mining concat a string for instance to save the motion e.g. RRRRRBB is going to give the used path and so each time we run on a new cell we insert the cell to the current path. So with back tracking we are able to be sure that the current path at the end is not already in the Set<String>.
in terme of time complexity: O(2^n*m)
and in term of space we are going to have as call in the call stack worst case (n*m). In addition we are going to store all the path in the Set so it's going to be O(???).


I'm trying to think of a better way. i'm trying to think of a memoizing cache, to be able when we reach a cell if it had been already crossed to add + 1 to nb of way, but it can't work, it's only at the end that we know if it's a valid path or not.

Because i know we have to use DP 2D i know we need 2D cache so int[][], maybe to store the cells state. But each cell can be cross multiple times and style have différents path



B X X
X X X
X X E


0 3 1  0

3 2 1  1

1 1 0  2

0 1 2

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;
private final static int[][] DIRECTIONS = {{0, 1},{1, 0}};



public int uniquePaths(int m, int n) {
	int[][] cache = new int[m][n];
	
   	return this.dfs(m, n, 0, 0, cache);
}

private int dfs(int m, int n, int row, int col, int[][] cache) {

	if(row < 0 || row >= m || col < 0 || col >= n) {
		return INVALIDE;
	}

	if(row == m - 1 && col == n - 1) {
		return VALIDE;
	}

	if(cache[row][col] != 0) {
		return cache[row][col];
	}

	int nbPath = 0;

	for(int[] direction: DIRECTIONS) {
        nbPath += this.dfs(m, n, row + direction[0], col + direction[1], cache);
	}
	cache[row][col] = nbPath;	

	return cache[row][col];
}
}















