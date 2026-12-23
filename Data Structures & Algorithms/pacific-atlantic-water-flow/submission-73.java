class Solution {


/*     
    time: O(n*m)
    space: O(n*m)


         [4,2,7,3,4]
         [7,4,6,4,7]
         [6,3,5,3,6]


      p= [.,.,.,.,.]
         [.,.,.,.,.]
         [.,.,.,.,.]

      a= [.,.,.,.,.]
         [.,.,.,.,.]
         [.,.,.,.,.]

*/


private final static int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};


public List<List<Integer>> pacificAtlantic(int[][] heights) {
	List<List<Integer>> result = new ArrayList<>();
	final int rowLimit = heights.length;
	final int colLimit = heights[0].length;

	boolean[][] pacific = new boolean[rowLimit][colLimit];
	boolean[][] atlantic = new boolean[rowLimit][colLimit];


	for(int row = 0; row < rowLimit; row++) {
		dfs(heights, 0, row, rowLimit, 0, colLimit, pacific);
		dfs(heights, 0, row, rowLimit, colLimit - 1, colLimit, atlantic);
	}

	for(int col = 0; col < colLimit; col++) {
		dfs(heights, 0, 0, rowLimit, col, colLimit, pacific);
		dfs(heights, 0, rowLimit - 1, rowLimit, col, colLimit, atlantic);
	}

	for(int row = 0; row < rowLimit; row++) {
		for(int col = 0; col < colLimit; col++) {
			boolean p = pacific[row][col];
			boolean a = atlantic[row][col];

			if(a == true && p == true) {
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


      p= [t,t,.,.,.]
         [t,.,.,.,.]
         [.,.,.,.,.]

      a= [.,.,.,.,.]
         [.,.,.,.,.]
         [.,.,.,.,.]

*/

private void dfs(int[][] heights, int previous, int row, int rowLimit, int col, int colLimit, boolean[][] ocean) {
	if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit) {
		return;
	}
	
	int current = heights[row][col];

	if(ocean[row][col]) {
		return;
	}

	if(previous > current) {
		return;
	}
	

	ocean[row][col] = true;

	for(int[] direction: DIRECTIONS) {
		dfs(heights, current, row + direction[0], rowLimit, col + direction[1], colLimit, ocean);
	}
}

}
