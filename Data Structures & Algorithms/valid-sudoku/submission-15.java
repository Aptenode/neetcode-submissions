class Solution {

/*


time: O(1)
space: O(1)

*/



/*
     1  2  3
  
     2  3  1

     3  1  2

[
"row:(0)=1"
"col:(0)=1"
"square:(0:0)=1"

]
*/

private final char BLANK = '.';

public boolean isValidSudoku(char[][] board) {
	Set<String> uniques = new HashSet<>();

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
            
			char cell = board[row][col];

            if(cell == BLANK) {
                continue;
            }

			String currentRow = "row: (" + row + ")=" + cell;
			String currentCol = "col: (" + col + ")=" + cell;
			String square = "square: (" + row / 3 + ":" + col / 3 + ")=" + cell;

			if(!uniques.add(currentRow) || !uniques.add(currentCol) || !uniques.add(square)) {
				return false;
			}

		}
	}

	return true;
}
}
