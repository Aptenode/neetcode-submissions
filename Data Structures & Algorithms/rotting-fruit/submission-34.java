class Solution {

private final static int ROTTEN_FRUIT = 2;
private final static int FRESH_FRUIT = 1;
private final static int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};



// [1,1,0],
// [0,1,1],
// [0,1,2]

//counter = 0
//nbFreshFruit = 5
//rottenFruits= [2,2]

public int orangesRotting(int[][] grid) {
	int counter = 0;
	int[] nbFreshFruit = new int[1];
	Deque<int[]> rottenFruits = this.initRottenFruit(grid, nbFreshFruit);

	
	while(!rottenFruits.isEmpty()) {
		int nbFruitToRot = rottenFruits.size();
		for(int i = 0; i < nbFruitToRot; i++) {
			int[] rottenFruit = rottenFruits.removeFirst();
			this.rottingFruitInAllDirections(grid, rottenFruit[0], rottenFruit[1], nbFreshFruit, rottenFruits);

		}
		if(!rottenFruits.isEmpty()) {
			counter++;
		}

	}

	if(nbFreshFruit[0] > 0) {
		return -1;
	}


    return counter;
}


// [1,1,0],
// [0,1,1],
// [0,1,2]
//row=2
//col=2
//nbFreshFruit = 5

private void rottingFruitInAllDirections(int[][] grid, int row, int col, int[] nbFreshFruit, Deque<int[]> rottenFruits) {

	for(int[] direction: DIRECTIONS) {
		this.rottingFruit(grid, row + direction[0], col + direction[1], nbFreshFruit, rottenFruits);
	}

}


private void rottingFruit(int[][] grid, int col, int row, int[] nbFreshFruit, Deque<int[]> rottenFruits) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}
	
	int cell = grid[row][col];
	if (cell != FRESH_FRUIT) {
		return;
	} 

    grid[row][col] = ROTTEN_FRUIT;

	rottenFruits.addLast(new int[] {row, col});
	nbFreshFruit[0]--;	

}



// [1,1,0],
// [0,1,1],
// [0,1,2]

//counter = 0
//nbFreshFruit = 5
//rottenFruits= [2,2]

private Deque<int[]> initRottenFruit(int[][] grid, int[] nbFreshFruit) {
	Deque<int[]> rottenFruits = new ArrayDeque<>();
	
	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if(cell == ROTTEN_FRUIT) {
				rottenFruits.addLast(new int[] {row, col});
			} else if (cell == FRESH_FRUIT) {
				nbFreshFruit[0]++;
			}
		}
	}

	return rottenFruits;
}


}
