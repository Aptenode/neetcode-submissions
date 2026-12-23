class Solution {
public int numIslands(char[][] grid) {
    int nbIslands = 0;

    // ["0","#","1","1","0"],
    // ["0","#","0","1","0"],
    // ["1","1","0","0","0"],
    // ["0","0","0","0","0"]
    //nbIslands=2

    for(int row = 0; row < grid.length; row++) {
        for(int col = 0; col < grid[row].length; col++) {
            if (this.dfs(grid, row, col)) {
                nbIslands++;
            }
        }

    }
    return nbIslands;
}

private boolean dfs(char[][] grid, int row, int col) {
    if (row < 0 || row >= grid.length || col < 0 || col >=  grid[row].length) {
        return false;
    }
    char cell = grid[row][col];
    if (cell == '#' || cell == '0') {
        return false;
    } 
    grid[row][col] = '#';
    this.dfs(grid, row + 1, col);
    this.dfs(grid, row - 1, col);
    this.dfs(grid, row, col + 1);
    this.dfs(grid, row, col - 1);

    return true;
}

}
