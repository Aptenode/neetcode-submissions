class Solution {

/*
time: 0(1), the board composed of 81 cells each time so it's not linear, it's fix.
space: i'm gonna use a Set of string but in wors case, i'm gonna have 81 x 3 so it's fix to.
*/

private static final char EMPTY_CELL = '.';

public boolean isValidSudoku(char[][] board) {
	Set<String> coordinates = new HashSet<>();

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {		
			char cell = board[row][col];
			if(cell == EMPTY_CELL) {
				continue;
			}
			
			String newRow = "row:" + row + " => " + cell;
			String newCol = "col:" + col + " => " + cell;
			String newSquare = "square:" + row / 3 + ":" + col  / 3 + " => " + cell;

			
			if(!coordinates.add(newRow) || !coordinates.add(newCol) || !coordinates.add(newSquare)) {
				return false;
			}
		}
	}

	return true;
}
}
