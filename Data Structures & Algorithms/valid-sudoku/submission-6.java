class Solution {

public boolean isValidSudoku(char[][] board) {
	if (board.length != 9) {
		return false;
   	}   

	Set<String> checker = new HashSet<>();

	for(int row = 0; row < board.length; row++) {
		for(int column = 0; column < board[row].length; column++) {
			char cell = board[row][column];
			if (cell == '.') {
				continue;
			}
			String currentRow = "row: " + row +"(" + cell + ")";
			String currentCol = "col: " + column +"(" + cell + ")";
			String square = "square:" + row / 3 + ":" + column / 3 +"(" + cell + ")";
			if (!checker.add(currentRow) || !checker.add(square) || !checker.add(currentCol)) {
				return false;
			}
		}
	}

	return true;

}
}
