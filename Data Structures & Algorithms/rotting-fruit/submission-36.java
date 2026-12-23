class Solution {

/*
I'm thinking of doing that with a bfs approach. So i'm going to run through the grid one time and regester the coordinate of the rotten fruit in a DEque. And so each time/lap i'm going to make rot the Neighbors cells if there a fresh fruit by adding their coordinates in the deque and replace the current value of the cell so 1 by a 2. And doing Nothing with empty cell. I'm going to use a counter at the begiging, and so when my deque is empty an comparing the counter to know if there is remaining of fresh fruit to return -1 or the time that the process took.


time: O(n), n is the size of the grid, we are running through each cell one time to register the rotten fruit

space: O(n), in worst case the deque is going to store all the cells.

*/

private final static int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};
private final static int EMPTY = 0;
private final static int FRESH = 1;
private final static int ROTTEN = 2;


/*
	[1,1,0]
	[0,1,1]
	[0,1,2]

deque={[2,2]}
nbFruitsToRotten=1
*/


public int orangesRotting(int[][] grid) {
	int time = 0;
	int[] nbFreshFruits = new int[1];
	Deque<int[]> deque = this.initDeque(grid, nbFreshFruits);


	while(!deque.isEmpty()) {
		int nbFruitsToRotten = deque.size();

		for(int i = 0; i < nbFruitsToRotten; i++) {
			int[] rottenFruit = deque.removeFirst();
			int row = rottenFruit[0];
			int col = rottenFruit[1];
			rottenNeighborsFreshFruitsinAllDirections(grid, row, col , deque, nbFreshFruits);			
		}
		if(!deque.isEmpty()) {
			time++;
		}
	}

	if(nbFreshFruits[0] != 0) {
		return -1;
	}

	return time;
}


private void rottenNeighborsFreshFruitsinAllDirections(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {
	for(int[] direction: DIRECTIONS) {
		rottenNeighborsFreshFruits(grid, row + direction[0], col + direction[1], deque, nbFreshFruits);
	}

}


/*
	[1,1,0]
	[0,2,2]
	[0,2,2]

deque={[[1,0]}
nbFruitsToRotten=1
nbFreshFruits=1
time=3
*/

private void rottenNeighborsFreshFruits(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}

	int cell = grid[row][col];
	if(cell != FRESH) {
		return;
	}

	deque.addLast(new int[] {row, col});
	grid[row][col] = ROTTEN;
	nbFreshFruits[0]--;
}



private Deque<int[]> initDeque(int[][] grid, int[] nbFreshFruits) {
	Deque<int[]> deque = new ArrayDeque<>();

	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if(cell == FRESH) {
				nbFreshFruits[0]++;
			} else if(cell == ROTTEN) {
				deque.addLast(new int[] {row, col});
			}
		}

	}

	return deque;

}

}