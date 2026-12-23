class Solution {
public boolean isValidSudoku(char[][] board) {
	Set<String> checker = new HashSet<>();


	for(int row = 0; row < board.length; row++) {
		for (int col = 0; col < board[row].length; col++) {
			char currentCell = board[row][col];
			if (currentCell == '.') {
				continue;
			}

			String rowStr = "row :"+ row + " (" + currentCell + ")";
			String colStr = "col :"+ col + " (" + currentCell + ")";
			String squareStr = "square :"+ row / 3 + ":" + col / 3 + " (" + currentCell + ")";

			if (!checker.add(rowStr) || !checker.add(colStr) || !checker.add(squareStr)) {
				return false;
			}
		
		}
	
	}

	return true;
        
}
}
