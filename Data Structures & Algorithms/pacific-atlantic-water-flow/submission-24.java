class Solution {

private final static int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};




//time: O(n * m) where n and m are the width and height of my array, and in worst case i'm gonna run through each cell and run through the two visited array  O(n * m) +  O(n * m) so  O(2(n * m)) =>  O(n * m)

//space: O(n * m) where n and m are the number of call in my call stack in worst case if each cell has the same value.
public List<List<Integer>> pacificAtlantic(int[][] heights) {
	final int ROWS = heights.length;
	final int COLS = heights[0].length;

	boolean[][] pacific = new boolean[ROWS][COLS];
	boolean[][] atlantic = new boolean[ROWS][COLS];

	List<List<Integer>> result = new ArrayList<>();

	for(int row = 0; row < ROWS; row++) {
		this.dfs(heights, row, 0, 0, pacific);
		this.dfs(heights, row, COLS - 1,  0, atlantic);
	}

	for(int col = 0; col < COLS; col++) {
		this.dfs(heights, 0, col, 0, pacific);
		this.dfs(heights, ROWS - 1, col,  0, atlantic);
	}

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






private void dfs(int[][] heights, int row, int col, int previous, boolean[][] visited) {
	if (row < 0 || row >= heights.length || col < 0 || col >= heights[row].length) {
		return;
	}

	int cell = heights[row][col];
	

	if (previous > cell || visited[row][col]) {
		return;
	}

	visited[row][col] = true;


	this.manageDirections(heights, row, col, cell, visited);

}



private void manageDirections(int[][] heights, int row, int col, int previous, boolean[][] visited) {
	
	for(int[] direction: DIRECTIONS) {
		this.dfs(heights, row + direction[0], col + direction[1], previous, visited);
	}


}

}
