class Solution {

private final static char ISLAND = '1';
private final static char WATER = '0';
private final static int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};



//["0","0","0","0","0"],
//["0","0","0","0","0"],
//["0","0","0","0","0"],
//["0","0","0","0","0"]


//time: O(n*m), n and m corresponding to the grid, and we are going to pass through each cell one time
//space: O(n*m), n and m corresponding to the grid, recursively in worst case we can have a path of the size of the grid in the callstack

public int numIslands(char[][] grid) {
	int nbOfIslands = 0;
	
	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			if (this.dfs(grid, row, col)){
				nbOfIslands++;
			}
		}
	}

	return nbOfIslands;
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