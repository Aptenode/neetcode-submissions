class Solution {


public int orangesRotting(int[][] grid) {
	int counter = 0;
	int[] freshFruit = new int[1];
    Deque<int[]> deque = this.initDeque(grid, freshFruit);
// [1,1,0],
// [0,1,1],
// [0,1,2]
//deque{}//freshFruit=5//counter=1//nbRottenFruit=1

	while(!deque.isEmpty()) {
		int nbRottenFruit = deque.size();

		for(int i = 0; i < nbRottenFruit; i++) {
			int[] rottenFruit = deque.removeFirst();
			int row = rottenFruit[0];
			int col = rottenFruit[1];
			this.rottingNeighbourCell(grid, row + 1, col, deque, freshFruit);	
			this.rottingNeighbourCell(grid, row - 1, col, deque, freshFruit);
			this.rottingNeighbourCell(grid, row, col + 1, deque, freshFruit);
			this.rottingNeighbourCell(grid, row, col - 1, deque, freshFruit);

		}
            if (!deque.isEmpty()) {
                counter++;
            }
	}

	if (freshFruit[0] > 0) {
		return -1;
	}
	return counter;
}

// [1,1,0],
// [0,1,2],
// [0,2,2]
//deque{[1,2],[2,1]}//freshFruit=2//counter=2//nbRottenFruit=2

private void rottingNeighbourCell(int[][] grid, int row, int col, Deque<int[]> deque, int[] freshFruit) {
	if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
		return;
	}
	
	int cell = grid[row][col];
	if (cell == 1) {
		deque.addLast(new int [] {row, col});
		grid[row][col] = 2;
		freshFruit[0]--;	
	}
}


// [1,1,0],
// [0,1,1],
// [0,1,2]
//deque[2,2]//freshFruit=5

private  Deque<int[]> initDeque(int[][] grid, int[] freshFruit){
	Deque<int[]> deque = new ArrayDeque<>();

	for(int row = 0; row < grid.length; row++) {
		for(int col = 0; col < grid[row].length; col++) {
			int cell = grid[row][col];
			if (cell == 2) {
				deque.addLast(new int[] {row, col});
			} else if (cell == 1) {
				freshFruit[0]++;
			}
		}
	}
	
	return deque;
}


}
