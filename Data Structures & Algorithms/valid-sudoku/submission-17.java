class Solution {
/*     
    time: O(1)
    space: O(1)

    1...
    ....
    ....
    1...

vis={
row=0:1
row=0:1
square=0:0=1
row=3:1
square=1:1=1
col=0:1
}
*/

    private final char BLANK = '.';
    public boolean isValidSudoku(char[][] board) {
        Set<String> visited = new HashSet<>();

        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                char cell = board[row][col];
                if(cell == BLANK) {
                   continue; 
                }
                String visitedRow = "row=" + row + ":" + cell;
                String visitedCol = "col=" + col + ":" + cell;
                String visitedSquare = "square=" + row / 3 + ":" + col / 3 + "=" + cell;

                if(!visited.add(visitedRow) || !visited.add(visitedCol) || !visited.add(visitedSquare)) {
                    return false;
                }
            }
        }
        return true;
    }

    
}
