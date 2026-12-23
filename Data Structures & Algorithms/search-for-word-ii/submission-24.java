class Solution {


private final static char VISITED = '#';


//aba, aca
// ["a","b"],
// ["s","a"]


// a
// 	b
// 	c
// 		a

public List<String> findWords(char[][] board, String[] words) {
	List<String> result = new ArrayList<>();
	TrieNode node = initTrieNode(words);

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			this.dfs(board, row, col, node, result);
		}
	}

    return result;
}

// ["a","b"],
// ["s","a"]


// a
// 	b
// 		a -> 
// 	c
// 		a -> X
	 

private void dfs(char[][] board, int row, int col, TrieNode node, List<String> result) {
	if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}

	char c = board[row][col];
	if (c == VISITED) {
		return;
	}	

	TrieNode child = node.children[c - 'a'];

	if (child == null) {
		return;
	}

	board[row][col] = VISITED; 

	if (child.word != null) {
		result.add(child.word);
		child.word = null;
	}

	this.dfs(board, row + 1, col, child, result);
	this.dfs(board, row - 1, col, child, result);
	this.dfs(board, row, col + 1, child, result);
	this.dfs(board, row, col - 1, child, result);
	
	board[row][col] = c;
}


private TrieNode initTrieNode(String[] words) {
	TrieNode start = new TrieNode();	


	for(String word : words) {
		TrieNode tmp = start;
		for(char c : word.toCharArray()) {
			int index = c - 'a';
			if (tmp.children[index] == null) {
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

	public TrieNode() {}

}
}
