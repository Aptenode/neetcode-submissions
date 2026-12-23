class Solution {
private final static int ROTTEN_FRUIT = 2;
private final static int FRESH_FRUIT = 1;





//[1,2,0],
//[0,2,2],
//[0,2,2]

//deque{[0,1]}
//freshFruits=1
//counter=3

public int orangesRotting(int[][] grid) {
	int counter = 0;
	int[] freshFruits = new int[1];
	Deque<int[]> rottenFruits = this.initDequeOfRottenFruit(grid, freshFruits);


	while(!rottenFruits.isEmpty()) {
		
		int nbRottenFruits = rottenFruits.size();

		for(int i = 0; i < nbRottenFruits; i++) {
			int[] rottenFruit = rottenFruits.removeFirst();
			int row = rottenFruit[0];
			int col = rottenFruit[1];
			this.rottenNeighbour(grid, rottenFruits, row + 1, col, freshFruits);
			this.rottenNeighbour(grid, rottenFruits, row - 1, col, freshFruits);
			this.rottenNeighbour(grid, rottenFruits, row, col + 1, freshFruits);
			this.rottenNeighbour(grid, rottenFruits, row, col - 1, freshFruits);
		}
		if (!rottenFruits.isEmpty()) {
			counter++;
		}
	}
	if(freshFruits[0] > 0) {
		return -1;
	}
	return counter;
}


private void rottenNeighbour(int[][] grid, Deque<int[]> rottenFruit, int row, int col,int[] freshFruits) {
	if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}
	int cell = grid[row][col];
	if (cell != FRESH_FRUIT) {
		return;
	}

	grid[row][col] = ROTTEN_FRUIT;
	freshFruits[0]--;
	rottenFruit.addLast(new int[]{row, col});
}




//[1,1,0],
//[0,1,1],
//[0,1,2]

//deque{[2,2]}
//freshFruits=5
//counter=0

private Deque<int[]> initDequeOfRottenFruit(int[][] grid, int[] freshFruits) {
	Deque<int[]> rottenFruit = new ArrayDeque<>();

	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if (cell == ROTTEN_FRUIT) {
				rottenFruit.addLast(new int[] {row, col});
			} else if (cell == FRESH_FRUIT) {
				freshFruits[0]++;
			}
		}
	}

	return rottenFruit;
}
}
