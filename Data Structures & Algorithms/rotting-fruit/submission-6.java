class Solution {
    
    public int orangesRotting(int[][] grid) {
        int[] nbFreshFruit = new int[1];
        Deque<int[]> deque = this.initializeDeque(grid, nbFreshFruit);
        int counter = 0;
        int height = grid.length;
        int width = grid[0].length;
        
        while(!deque.isEmpty()) {
            
            int nbLap = deque.size();
            for(int i = 0; i < nbLap; i++) {
                int[] rottenFruit = deque.removeFirst();
                this.rottenNeighbours(grid, rottenFruit[0] - 1, rottenFruit[1], deque, nbFreshFruit);
                this.rottenNeighbours(grid, rottenFruit[0] + 1, rottenFruit[1], deque, nbFreshFruit);
                this.rottenNeighbours(grid, rottenFruit[0], rottenFruit[1] + 1, deque, nbFreshFruit);
                this.rottenNeighbours(grid, rottenFruit[0], rottenFruit[1] - 1, deque, nbFreshFruit);
            }    
            if (!deque.isEmpty()) {
                counter++;
            }
        }
        return  nbFreshFruit[0] == 0 ? counter : -1;
    }

    private void rottenNeighbours(int[][] grid, int row, int col, Deque<int[]> deque, int[] nbFreshFruit) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return;
        }
        int cell = grid[row][col];

        if (cell == 1) {
            deque.addLast(new int[] {row, col});
            grid[row][col] = 2;
            nbFreshFruit[0]--;
        }
    }

    private Deque<int[]> initializeDeque(int[][] grid, int[] nbFreshFruit) {
        Deque<int[]> deque = new ArrayDeque<>();

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {
                int cell = grid[row][col];
                if(cell == 2) {
                    deque.addLast(new int[] {row, col});
                } else if (cell == 1) {
                    nbFreshFruit[0]++;
                }
            }

        }

        return deque;
    }
}
