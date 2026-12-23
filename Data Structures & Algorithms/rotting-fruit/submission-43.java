class Solution {
/*     
    time: O(n*m)
    space: O(n*m)

    Small grid and we have to spread from starting cell and count time.
    grid traversal bfs level by level

    22.
    .22
    .22

deque[]
t=4
fresh=5
*/
    
    private final int FRESH_FRUIT = 1;
    private final int ROTTEN_FRUIT = 2;
    private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

    private int nbFreshFruits = 0;

    public int orangesRotting(int[][] grid) {
        int counter = 0;
        Deque<int[]> deque = initDequeWithRottenFruit(grid);

        while(!deque.isEmpty()) {
            int snapshot = deque.size();

            for(int i = 0; i < snapshot; i++) {
                int[] element = deque.removeFirst();
                spreadRottenCells(grid, element[0], element[1], deque);
            }
            if(!deque.isEmpty()) {
                counter++;
            }
        }

        if(nbFreshFruits == 0) {
            return counter;
        }

        return -1;
    }


    private void spreadRottenCells(int[][] grid, int row, int col, Deque<int[]> deque) {
        for(int[] direction: DIRECTIONS) {
            rotFreshFruit(grid, row + direction[0], col + direction[1], deque);
        }
    }

/*
    12.
    .22
    .22

deque[2]
t=4
fresh=0
*/

    private void rotFreshFruit(int[][] grid, int row, int col, Deque<int[]> deque) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
            return;
        }
        int cell = grid[row][col];
        if(cell != FRESH_FRUIT) {
            return; 
        }

        grid[row][col] = ROTTEN_FRUIT;
        nbFreshFruits--;
        deque.addLast(new int[] {row, col});
    }


    private Deque<int[]> initDequeWithRottenFruit(int[][] grid) {
        Deque<int[]> deque = new ArrayDeque<>();

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {
                int cell = grid[row][col];
                if(cell == ROTTEN_FRUIT) {
                    deque.addLast(new int[] {row, col});
                } else if(cell == FRESH_FRUIT) {
                    nbFreshFruits++;
                }
            }

        }
        return deque;
    }
}
