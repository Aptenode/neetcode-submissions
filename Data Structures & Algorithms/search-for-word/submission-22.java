class Solution {
public boolean exist(char[][] board, String word) {

	// ["A","B","C","D"] //word=ABA
 	// ["S","A","A","T"]
  	// ["A","C","A","E"]

	// [null,null,null,null]
 	// [null,null,null,null]
  	// [null,null,null,null]

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {	
			if (this.dfs(board, row, col, word, 0)) {
				return true;
			} 

		}
	}

	return false;
}





	// ["A","B","C","D"] //word=ABA
 	// ["S","A","A","T"]
  	// ["A","C","A","E"]

	// [true,true,null,null]
 	// [null,null,null,null]
  	// [null,null,null,null]


	// row = 0 // col = 0 // index=0
	//ABA
	//^
	

private boolean dfs(char[][] board, int row, int col, String word, int wordIndex) {
	if (wordIndex == word.length()) {
		return true;
	}

	if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return false;
	}

	if (board[row][col] != word.charAt(wordIndex)) {
		return false;
	}

	if (board[row][col] == '#') {
		return false;
	}
	board[row][col] = '#';

	boolean result = dfs(board, row + 1, col, word, wordIndex + 1) ||
		dfs(board, row - 1, col, word, wordIndex + 1) ||
		dfs(board, row, col + 1, word, wordIndex + 1) ||
		dfs(board, row, col - 1, word, wordIndex + 1);

	board[row][col] = word.charAt(wordIndex);

	return result;

}


}
