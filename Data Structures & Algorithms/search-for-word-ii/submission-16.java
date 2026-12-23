class Solution {
public List<String> findWords(char[][] board, String[] words) {
	TrieNode node = this.instanciateTrieNode(words);
	List<String> result = new ArrayList<>();	

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			this.dfs(board, node, row, col, result);
		}
	}

	return result;
}


private void dfs(char[][] board, TrieNode node, int row, int col, List<String> result) {
	
	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}

	char c = board[row][col];
	
	if(c == '#') {
		return;
	}
	
	TrieNode child = node.children[c - 'a'];	

	if(child == null) {
		return;
	}

	board[row][col] = '#';
	
	if(child.word != null) {
		result.add(child.word);	
		child.word = null;
	}



	this.dfs(board, child, row + 1, col, result);
	this.dfs(board, child, row - 1, col, result);
	this.dfs(board, child, row, col + 1, result);
	this.dfs(board, child, row, col - 1, result);

	board[row][col] = c;
}


private TrieNode instanciateTrieNode(String[] words) {
	TrieNode start = new TrieNode();


	for(String word: words) {
        TrieNode tmp = start;
		for(char c: word.toCharArray()) {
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
	public TrieNode[] children = new TrieNode[26];
	public String word;

	public TrieNode() {
	}
}

}