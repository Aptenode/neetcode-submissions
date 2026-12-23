class Solution {

private final static int ROTTEN_FRUIT = 2;
private final static int FRESH_FRUIT = 1;
private final static int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};


// [1,1,0]
// [0,1,1]
// [0,1,2]

//nbFreshFruits=5
//deque[]


//time: O(n*m) where n and m represent the width and height of the grid. O(n*m) + O(n*m) = O(2(n*m)) => O(n*m)
//space: O(n*m) using a deque that can store all the grid's cell
public int orangesRotting(int[][] grid) {
	
	int counter = 0;
	int[] nbFreshFruits = new int[1];
	Deque<int[]> deque = initDeque(grid, nbFreshFruits);



// [1,1,0]
// [0,1,1]
// [0,1,2]

//nbFreshFruits=5
//deque[{2,2}]

	while(!deque.isEmpty()) {
		int nbFruitToRotting = deque.size();
		for(int i = 0; i < nbFruitToRotting; i++) {
			int[] rottenFruit = deque.removeFirst();
			this.rottingNeighboursFreshFruit(grid, rottenFruit[0], rottenFruit[1], deque, nbFreshFruits);
		}
		if(!deque.isEmpty()) {
			counter++;
		}
	}
	if (nbFreshFruits[0] > 0) {
		return -1;
	}
	return counter;
}

// [1,1,0]
// [0,1,1]
// [0,1,2]

//nbFreshFruits=5
//deque[{2,2}]
private void rottingNeighboursFreshFruit(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {

	for(int[] direction: DIRECTIONS) {
		this.rottingNeighbourFreshFruit(grid, row + direction[0], col + direction[1], deque, nbFreshFruits);
	}

}

private void rottingNeighbourFreshFruit(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruits) {
	if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}

	int cell = grid[row][col];

	if (cell !=  FRESH_FRUIT) {
		return;
	}

	
	grid[row][col] = ROTTEN_FRUIT;
	deque.addLast(new int[]{row, col});
	nbFreshFruits[0]--;
}



// [1,1,0]
// [0,1,1]
// [0,1,2]

//nbFreshFruits=5
//deque[{2,2}]



private Deque<int[]> initDeque(int[][] grid, int[] nbFreshFruits) {
	Deque<int[]> deque = new ArrayDeque<>();

	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if(cell == ROTTEN_FRUIT) {
				deque.addLast(new int[] {row, col});
			} else if (cell == FRESH_FRUIT) {
				nbFreshFruits[0]++;
			}
		}
	}

	return deque;
}
}