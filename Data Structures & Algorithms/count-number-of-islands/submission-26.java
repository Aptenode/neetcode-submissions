class Solution {
/*     
    time: O(n*m)
    space: O(n*m)

    N=100 Forbids backtracking.
    DFS with 4 direction exploration. we can have cycle so i can use additional data structure to save visited cell or modified in place cells.

*/

    private static final char WATER = '0';
    private static final char ISLAND = '1';
    private static final int[][] DIRECTIONS = {{1,0},{-1,0},{0,1},{0,-1}};

    public int numIslands(char[][] grid) {
        int counter = 0;

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {
                char cell = grid[row][col];
                if(cell == ISLAND) {
                    dfs(grid, row, col);
                    counter++;
                }

            }

        }


        return counter;
    }
/*

    0.0.0.
    ..00..
    ..0...
    ..0...

counter=3

*/
    private void dfs(char[][] grid, int row, int col) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return;
        }

        char cell = grid[row][col];

        if(cell == WATER) {
            return;
        }

        grid[row][col] = WATER;

        for(int[] direction: DIRECTIONS) {
            dfs(grid, row + direction[0], col + direction[1]);
        }

    }
}
