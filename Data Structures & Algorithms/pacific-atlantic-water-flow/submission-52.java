class Solution {

/*

time: O(n+m*4^n*m)
space: O(n*m)


  [4,2,7,3,4],
  [7,4,6,4,7],
  [6,3,5,3,6]

p=[. . . . .]
  [. . . . .]
  [. . . . .]

a=[. . . . .]
  [. . . . .]
  [. . . . .]

*/

private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

public List<List<Integer>> pacificAtlantic(int[][] heights) {
	List<List<Integer>> result = new ArrayList<>();

	final int ROW = heights.length;
	final int COL = heights[0].length;

	boolean[][] pacific = new boolean[ROW][COL];
	boolean[][] atlantic = new boolean[ROW][COL];

	for(int row = 0; row < ROW; row++) {
		this.dfs(heights, row, 0, ROW, COL, 0, pacific);
		this.dfs(heights, row, COL - 1, ROW, COL, 0, atlantic);
	}

	for(int col = 0; col < COL; col++) {
		this.dfs(heights, 0, col, ROW, COL, 0, pacific);
		this.dfs(heights, ROW - 1, col, ROW, COL, 0, atlantic);
	}

    this.extractCommonCells(ROW, COL, pacific, atlantic, result);

	return result;
}


private void dfs(int[][] heights, int row, int col, int rowLimit, int colLimit, int previousLevel, boolean[][] ocean) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit ) {
		return;
	}
	int currentLevel = heights[row][col];

	if(previousLevel > currentLevel || ocean[row][col]) {
		return;
	}
	
	ocean[row][col] = true;
	
	for(int[] direction: DIRECTIONS) {
		this.dfs(heights, row + direction[0], col + direction[1], rowLimit, colLimit, currentLevel, ocean);	
	}
}


private void extractCommonCells(int ROW, int COL, boolean[][] pacific, boolean[][] atlantic, List<List<Integer>> result) {

	for(int row = 0; row < ROW; row++) {
		for(int col = 0; col < COL; col++) {
			boolean cPacific = pacific[row][col];
			boolean cAtlantic = atlantic[row][col];
			if(cPacific && cAtlantic) {
				result.add(Arrays.asList(row, col));
			}
		}
	}
}
}
