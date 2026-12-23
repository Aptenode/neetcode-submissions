class Solution {

private final static char ISLAND = '1';
private final static char WATER = '0';

    // ["0","0","0","0","0"],
    // ["0","0","0","0","0"],
    // ["0","0","0","0","0"],
    // ["0","0","0","0","0"]

//time: O(n*m) where n and m corresponding of the size of the grid
//space: O(n*m) where n and m corresponding of the size of the grid of one path and so the number of the call in the callStack


public int numIslands(char[][] grid) {
	int nbIslands = 0;
	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			if (this.dfs(grid, row, col)) {
				nbIslands++;
			}
		}
	}
	return nbIslands;
}


private boolean dfs(char[][] grid, int row, int col) {
	if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return false;
	}
	char cell = grid[row][col];
	
	if (cell != ISLAND) {
		return false;
	}
	
	grid[row][col] = WATER;

	this.dfs(grid, row + 1, col);
	this.dfs(grid, row - 1, col);
	this.dfs(grid, row, col + 1);
	this.dfs(grid, row, col - 1);

	return true;
}
}
