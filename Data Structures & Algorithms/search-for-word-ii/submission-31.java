class Solution {

private final static char VISITED = '#';
private final static int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

public List<String> findWords(char[][] board, String[] words) {
	List<String> result = new ArrayList();
	TrieNode start = initTrieNode(words);

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			this.dfs(board, row, col, start, result);
		}
	}

	return result;
}


//aba, ab, abc

//##
//CA

	            // a
                //   | |  |  |
                //   N(b) N  N
                //   | |  |  |
                //   N(a)(c) N

private void dfs(char[][] board, int row, int col, TrieNode node, List<String> result) {
	if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}
	char cell = board[row][col];

	if (cell == VISITED) {
		return;
	}
	
	TrieNode child = node.children[cell - 'a'];

	if (child == null) {
		return;
	}
	
	board[row][col] = VISITED;

	if (child.word != null) {
		result.add(child.word);
		child.word = null;
	}	


	this.manageDirections(board, row, col, child, result);


	board[row][col] = cell;

}


private void manageDirections(char[][] board, int row, int col, TrieNode node, List<String> result) {

	for(int[] direction: DIRECTIONS) {
		this.dfs(board, row + direction[0], col + direction[1], node, result);
	}

}


//aba, ab, abc
        // ^
//AB
//CA

	            // a
                //   | |  |  |
                //   N(b) N  N
                //   | |  |  |
                //   N(a)(c) N

private TrieNode initTrieNode(String[] words) {
	TrieNode start = new TrieNode();
	
	for(String word: words) {
		TrieNode tmp = start;
		for(int i = 0; i < word.length(); i++) {
			char c = word.charAt(i);
			int index = c - 'a';
			if(tmp.children[index] == null) {
				tmp.children[index] = new TrieNode();
			}
			tmp = tmp.children[index];
		}
		tmp.word = word;
	}

	return start;

}


private static class TrieNode {
	TrieNode[] children = new TrieNode[26];
	String word;	

	public TrieNode() {
	}
}


}