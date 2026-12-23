class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pacific = new boolean[heights.length][heights[0].length];

        for (int row = 0; row < heights.length; row++) {
            this.dfs(heights, row, 0, 0, pacific);
        }
        for (int col = 0; col < heights[0].length; col++) {
            this.dfs(heights, 0, col, 0, pacific);
        }

        boolean[][] atlantic = new boolean[heights.length][heights[0].length];

        for (int row =  heights.length - 1; row >= 0 ; row--) {
            this.dfs(heights, row, heights[0].length - 1, 0, atlantic);
        }
        for (int col = heights[0].length - 1; col >= 0; col--) {
            this.dfs(heights, heights.length - 1, col, 0, atlantic);
        }


        return getSameVisitedCell(pacific, atlantic);


    }

    private List<List<Integer>> getSameVisitedCell(boolean[][] pacific, boolean[][] atlantic) {
        List<List<Integer>> result = new ArrayList<>();

        for (int row = 0; row < pacific.length; row++) {
            for (int col = 0; col < pacific[row].length; col++) {
                boolean pCell = pacific[row][col];
                boolean aCell = atlantic[row][col];
                if(pCell && aCell) {
                    result.add(new ArrayList<>(List.of(row, col)));
                }
            }
        }
        
        return result;
    }



    private void dfs(int[][] grid, int row, int col, int previous, boolean[][] visited) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return;
        }
        int cell = grid[row][col];
        
        if (visited[row][col]) {
            return;
        }

        if (previous > cell) {
            return;
        }

        visited[row][col] = true;

        this.dfs(grid, row + 1, col, cell, visited);
        this.dfs(grid, row - 1, col, cell, visited);
        this.dfs(grid, row, col + 1, cell, visited);
        this.dfs(grid, row, col - 1, cell, visited);
    }
}
