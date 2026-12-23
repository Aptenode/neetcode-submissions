class Solution {

public boolean isValidSudoku(char[][] board) {
       	if (board == null) {
		return false;
	}

	Set<String> store = new HashSet<>();

	for(int row = 0; row < board.length; row++) {
		for(int column = 0; column < board[row].length; column++) {
			char cell = board[row][column];
			if (cell == '.') {
				continue;
			}
			
			String sRow = "row: " + row + "(" + cell + ")";
			String sColumn = "column: " + column + "(" + cell + ")";
			String sSquare = "square: " + row / 3 + ":" + column / 3 + "(" + cell + ")";
			if (!store.add(sRow) || !store.add(sColumn) || !store.add(sSquare)) {
				return false;
			}
		}
	}

	return true;

}
}
