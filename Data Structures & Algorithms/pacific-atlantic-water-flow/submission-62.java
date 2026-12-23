class Solution {

/*
time: O(n*m)
space: O(n*m)

  [4,2,7,3,4],
  [7,4,6,4,7],
  [6,3,5,3,6]

  [t,t,.,.,.],
  [t,.,.,.,.],
  [.,.,.,.,.]

*/

private final boolean VISITED = true;
private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

public List<List<Integer>> pacificAtlantic(int[][] heights) {
	final int ROW = heights.length;
	final int COL = heights[0].length;
	
	boolean[][] pacific = new boolean[ROW][COL];
	boolean[][] atlantic = new boolean[ROW][COL];
	

	for(int row = 0; row < ROW; row++) {
		this.dfs(heights, row, 0, ROW, COL, pacific, 0);
		this.dfs(heights, row, COL - 1, ROW, COL, atlantic, 0);
	
	}

	for(int col = 0; col < COL; col++) {
		this.dfs(heights, 0, col, ROW, COL, pacific, 0);
		this.dfs(heights, ROW -1, col, ROW, COL, atlantic, 0);
	}



	return this.extractCommonCells(pacific, atlantic, ROW, COL);
}


/*
  [4,2,7,3,4],
  [7,4,6,4,7],
  [6,3,5,3,6]

  [t,t,.,.,.],
  [t,.,.,.,.],
  [.,.,.,.,.]

*/

private void dfs(int[][] heights, int row, int col, int rowLimit, int colLimit, boolean[][] ocean, int previous) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit) {
		return;
	}
		
	int cell = heights[row][col];
	if(cell < previous || ocean[row][col] == VISITED) {
		return;
	}
	
	ocean[row][col] = VISITED;

	for(int[] direction: DIRECTIONS) {
		this.dfs(heights, row + direction[0], col + direction[1], rowLimit, colLimit, ocean, cell);
	}
}


private List<List<Integer>> extractCommonCells(boolean[][] pacific, boolean[][] atlantic, int rowLimit, int colLimit) {
	List<List<Integer>> result = new ArrayList<>();

	for(int row = 0; row < rowLimit; row++) {
		for(int col = 0; col < colLimit; col++) {
			boolean cPacific = pacific[row][col];
			boolean cAtlantic = atlantic[row][col];
			if(cPacific && cAtlantic) {
				result.add(Arrays.asList(row, col));
			}
		}
	}
	
	return result;
}

}
