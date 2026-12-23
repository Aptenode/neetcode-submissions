class Solution {

/*
I'm thinking of making it in 3 times and in reverse order. I'm going to handle the pacific possibilities, i'm going to run from the pacific size, and try to register all cell that increase, so i'm going to recursively run from each possibilities in 4D and try to find a next value >= to the current cell. I'm going to store it in an boolean[][] array. I'm going to do the same for the atlantic side. At the end i'm going to run through both array at the same time and if the both cell are true meaning it's a common cell that is able to flow water in both ocean at the same time.


time: O(n*m) where n is the width and m the height of the grid. In worst case i'm gonna run through it two time, if for instance we have only 1 cell's value, O(n*m) + O(n*m) => O(n*m), Plus i'm going to run a last time on an array of the size on the input two compare the possible cell but still remaining O(n*m).
space: O(n*m), i'm going to use two boolean [][] array of the size of the input so it's going to be O(n*m) + O(n*m) => O(n*m);


  [4,2,7,3,4]
  [7,4,6,4,7]
  [6,3,5,3,6]


p [f,f,f,f,f]
  [f,f,f,f,f]
  [f,f,f,f,f]

a [f,f,f,f,f]
  [f,f,f,f,f]
  [f,f,f,f,f]

ROW=3
COL=5
*/


private final static int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};

public List<List<Integer>> pacificAtlantic(int[][] heights) {
	int ROW = heights.length;
	int COL = heights[0].length;


	boolean[][] pacific = new boolean[ROW][COL];
	boolean[][] atlantic = new boolean[ROW][COL];

	for(int row = 0; row < ROW; row++) {
		this.dfs(heights, row, 0, pacific, 0);
		this.dfs(heights, row, COL - 1, atlantic, 0);
	}

	for(int col = 0; col < COL; col++) {
		this.dfs(heights, 0, col, pacific, 0);
		this.dfs(heights, ROW - 1, col, atlantic, 0);
	}

	return this.getIdenticalCells(pacific, atlantic); 
}



private List<List<Integer>> getIdenticalCells(boolean[][] pacific, boolean[][] atlantic) {
	List<List<Integer>> result = new ArrayList<>();

	for(int row = 0; row < pacific.length; row++) {
		for(int col = 0; col < pacific[row].length; col++) {
			boolean atlanticCell = atlantic[row][col];
			boolean pacificCell = pacific[row][col];

			if(atlanticCell && pacificCell) {
				result.add(Arrays.asList(row, col));
			}
		}
	}

	return result;
}

/*

  [4,2,7,3,4]
  [7,4,6,4,7]
  [6,3,5,3,6]


p [t,f,f,f,f]
  [t,f,f,f,f]
  [t,f,f,f,f]

*/



private void dfs(int[][] heights, int row, int col, boolean[][] visited, int previousLevel) {
	if(row < 0 || row >= heights.length || col < 0 || col >= heights[row].length) {
		return;
	}

	int currentLevel = heights[row][col];
	if(previousLevel > currentLevel || visited[row][col] == true) {
		return;
	}
	
	visited[row][col] = true;
	

	for(int[] direction : DIRECTIONS) {
		this.dfs(heights, row + direction[0], col + direction[1], visited, currentLevel);
	}

}




}