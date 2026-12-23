class Solution {

/*
I'm thinking of doing it recursively, i'm running iteratively on the grid, for each cell, if it's an island, i'm going to run through the Neighbors cells recursively in four directions and continuing the recursion only if it's island cell.

time: O(n*m) n and m are the width and height of the grid. in worst case where our grid is only island i'm going to run through each cell with recursion. If it's only water, we are running through each cell iterativel.

space: O(n*m) where recursively we are running through all the cell, so the size of grid is the nb of call in the call stack.
*/

/*
    ["0","0","0","0","0"],
    ["0","0","0","0","0"],
    ["0","0","0","0","0"],
    ["0","0","0","0","0"]
*/

private final static int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};
private final static char WATER = '0';
private final static char ISLAND = '1';

public int numIslands(char[][] grid) {

	int counter = 0;
	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			if(this.dfs(grid, row, col)) {
				counter++;
			}
		}
	}

	return counter;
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
		this.dfs(grid, row + direction[0], col + direction[1]);
	}

	return true;
}


}

















