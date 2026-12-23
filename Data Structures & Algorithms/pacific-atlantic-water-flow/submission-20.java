class Solution {
private final static int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

//P  P   P
//P[[1],[1]]A
//P[[1],[1]]A
//   A   A
//
public List<List<Integer>> pacificAtlantic(int[][] heights) {
	final int ROWS = heights.length;
	final int COLS = heights[0].length;

	boolean[][] pacific = new boolean[ROWS][COLS];
	boolean[][] atlantic = new boolean[ROWS][COLS];

	for(int row = 0; row < ROWS; row++) {
		this.dfs(heights, row, 0, 0, pacific);
		this.dfs(heights, row, COLS - 1, 0, atlantic);
	}

	for(int col = 0; col < COLS; col++) {
		this.dfs(heights, 0, col, 0, pacific);
		this.dfs(heights, ROWS - 1, col, 0, atlantic);
	}

	return this.getEqualCellsCoor(pacific, atlantic);
}


private List<List<Integer>>  getEqualCellsCoor(boolean[][] pacific, boolean[][] atlantic) {
	List<List<Integer>> result = new ArrayList<>();

	for(int row = 0; row < pacific.length; row++) {
		for(int col = 0; col < pacific[row].length; col++) {
			boolean pCell = pacific[row][col];
			boolean aCell = atlantic[row][col];
			if (pCell && aCell) {
				result.add(Arrays.asList(row, col));
			}
		}
	}

	return result;
}


//P  P   P
//P[[P],[P]]A
//P[[P],[P]]A
//   A   A
//

private void dfs(int[][] grid, int row, int col, int previous, boolean[][] visited) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}

	int cell = grid[row][col];
	
	if (previous > cell || visited[row][col]) {
		return;
	}
	
	visited[row][col] = true;
	for(int[] direction: DIRECTIONS) {
		this.dfs(grid, row + direction[0], col + direction[1], cell, visited);
	}
}
}
