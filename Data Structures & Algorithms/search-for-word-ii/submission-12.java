class Solution {




public List<String> findWords(char[][] board, String[] words) {
	List<String> result = new ArrayList<>();
	TrieNode trie = this.instanciateTrieNode(words);
		
	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			this.dfs(board, row, col, trie, result);
		}	
	}

	return result;
}




private void dfs(char[][] board, int row, int col, TrieNode trie, List<String> result) {
	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}
	char c = board[row][col];
    if (c == '#') {
        return;
    }
	TrieNode node = trie.children[c - 'a'];
	if(node == null) {
		return;
	}

    board[row][col] = '#';
	if(node.word != null) {
		result.add(node.word);
		node.word = null;
	}

	
	this.dfs(board, row + 1, col, node, result);
	this.dfs(board, row - 1, col, node, result);
	this.dfs(board, row, col + 1, node, result);
	this.dfs(board, row, col - 1, node, result);
	board[row][col] = c;
}



private TrieNode instanciateTrieNode(String[] words) {
	TrieNode trie = new TrieNode();
	for(String word : words) {
		TrieNode tmp = trie;

		for(char c : word.toCharArray()) {
			int index = c - 'a';
			if (tmp.children[index] == null) {
				tmp.children[index] = new TrieNode();
			}		
			tmp = tmp.children[index]	;
		}
		tmp.word = word;
	}
	return trie;	
}


private static class TrieNode {
	TrieNode[] children = new TrieNode[26];
	String word;

	public TrieNode() {
	}
}
}
