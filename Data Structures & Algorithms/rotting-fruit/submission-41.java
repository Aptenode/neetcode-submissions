class Solution {

/*


[1,1,0],
[0,2,2],
[0,2,2]


deque=[[1,1]]

nbFresh=1

time: O(n*m+k) n and m are the matrix size and k the nb of fresh fruit to rotten
space: O(n*m)


*/

private final int BLANK = 0;
private final int FRESH = 1;
private final int ROTTEN = 2;
private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

/*
[1,1,0],
[0,2,2],
[0,2,2]

time=0
nbFreshFruits=2
deque=[{1,1}]

*/

public int orangesRotting(int[][] grid) {
	int[] nbFreshFruits = new int[1];
	Deque<int[]> deque = this.scanGrid(grid, nbFreshFruits);
	int timeToRottenGrid = 0;

	while(!deque.isEmpty()) {
		int nbLap = deque.size();

		for(int i = 0; i < nbLap; i++) {
			int[] cell = deque.removeFirst();
			int row = cell[0];
			int col = cell[1];
			this.rottenSideFreshFruits(grid, row, col, deque, nbFreshFruits);
			
		}

		if(!deque.isEmpty()) {
			timeToRottenGrid++;
		} 
	}

	if(nbFreshFruits[0] != 0) {
		return -1;
	}

	return timeToRottenGrid;
}

/*
[1,1,0],
[0,1,2],
[0,1,2]

row=2
col=2
nbFreshFruits=3
deque=[{1,2},{2,1}]
*/


private void rottenCurrentCell(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}
	
	int cell = grid[row][col];
	if(cell == FRESH) {
		grid[row][col] = ROTTEN;
		nbFreshFruits[0]--;
		deque.addLast(new int[] {row, col});
	}
}

/*
[1,1,0],
[0,1,1],
[0,1,2]

row=2
col=2
nbFreshFruits=5
deque=[{}]
*/

private void rottenSideFreshFruits(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {
	for(int direction[]: DIRECTIONS) {
		this.rottenCurrentCell(grid, row + direction[0], col + direction[1], deque, nbFreshFruits);
	}
}


/*
[1,1,0],
[0,1,1],
[0,1,2]

time=0
nbFreshFruits=5
deque=[{2,2}]
*/

private Deque<int[]> scanGrid(int[][] grid, int[] nbFreshFruits) {
	Deque<int[]> deque = new ArrayDeque<>();

	for(int row= 0; row < grid.length; row++) {
		for(int col= 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if(cell == ROTTEN) {
				deque.addLast(new int[] {row, col});
			} else if(cell == FRESH) {
				nbFreshFruits[0]++;
			}
		}
	}	

	return deque;
}

}
