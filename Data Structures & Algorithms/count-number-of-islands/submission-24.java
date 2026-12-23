class Solution {

/*

    ["0","1","1","1","0"],
    ["0","1","0","1","0"],
    ["1","1","0","0","0"],
    ["0","0","0","0","0"]


    ["1","1","0","0","1"],
    ["1","1","0","0","1"],
    ["0","0","1","0","0"],
    ["0","0","0","1","1"]


time: O(n*m)
space: O(n*m)


*/


private final int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};
private final char WATER = '0';
private final char ISLAND = '1';

public int numIslands(char[][] grid) {
	int nbIslands = 0;

	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			char cell = grid[row][col]; 
			if(cell == ISLAND && this.dfs(grid, row, col)) {
				nbIslands++;
			}
		}
	}

	return nbIslands;
}

/*
    ["0","0","0","0","0"],
    ["0","0","0","0","0"],
    ["0","0","1","0","0"],
    ["0","0","0","1","1"]

*/

private boolean dfs(char[][] grid, int row, int col) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return false;
	}

	char cell = grid[row][col];
	if(cell == WATER) {
		return false;
	}

	grid[row][col] = WATER;
	
	for(int[] direction: DIRECTIONS) {
		this.dfs(grid, row + direction[0], col + direction[1]);
	}

	return true;
}



}










