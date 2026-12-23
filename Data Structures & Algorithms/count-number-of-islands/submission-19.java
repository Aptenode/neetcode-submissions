class Solution {

private final static char WATER = '0';
private final static char ISLAND = '1';
private final static int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};


//time: O(n*m), where n and m are the size of the matrix, it's not possible through all the grid more than once
//space: O(n*m), in worst case if the grid is composed of only island cell, we are going to recursively move through all the grid and so have n*m call in the callstack

public int numIslands(char[][] grid) {
	int nbIslands = 0;


    // ["0","0","0","1","0"],
    // ["0","0","0","1","0"],
    // ["0","0","0","0","0"],
    // ["0","0","0","0","0"]


	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			if(dfs(grid, row, col)) {
				nbIslands++;	
			}
		}
	}

	return nbIslands;
}

private boolean dfs(char[][] grid, int row, int col) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return false;
	}

	char cell = grid[row][col];
	if(cell != ISLAND) {
		return false;
	}

	grid[row][col] = WATER;	

	for(int[] direction: DIRECTIONS) {
		this.dfs(grid, row + direction[0], col + + direction[1]);
	}


	return true;

}



}