class Solution {
	private final static int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};


//   [1,3,1],
//   [1,5,1]
//   [1,3,1]

// pacific
//   [false,false,false],
//   [false,false,false],
//   [false,false,false],

// atlantic
//   [false,false,false],
//   [false,false,false],
//   [false,false,false],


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


	
	return getTwinCells(ROWS, COLS, pacific, atlantic);
}



//   [1,3,1],
//   [1,5,1]
//   [1,3,1]

// pacific
//   [true,true,false],
//   [true,true,false],
//   [true,true,false],

private void dfs(int[][] grid, int row, int col, int prev, boolean[][] visited) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}

	int cell = grid[row][col];
	if(prev > cell) {
		return;
	}

	if(visited[row][col]) {
		return;
	}


	visited[row][col] = true;	

	for(int[] direction: DIRECTIONS) {
		this.dfs(grid, row + direction[0], col + direction[1], cell, visited);
	}

}



private List<List<Integer>>  getTwinCells(int ROWS, int COLS, boolean[][] pacific, boolean[][] atlantic) {
	List<List<Integer>> result = new ArrayList<>();
	for(int row = 0; row < ROWS; row++) {
		for(int col = 0; col < COLS; col++) {
			boolean pacificCell = pacific[row][col];
			boolean atlanticCell = atlantic[row][col];
			if(pacificCell && atlanticCell) {
				//todo fix the insertion of row and col
				result.add(Arrays.asList(row, col));
			}
		}
	
	}

	return result;
}
}