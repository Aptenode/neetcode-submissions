class Solution {


/*
I'm thinking of using prefix approach with TrieNode. i'm going to run through my words, and create the tree from trieNode structur, to create the combination trie. After that i'm going to run through my grid, and try for each starting cell all possible path in the grid and in comparison in trie. Meaning try to find all the possible word in the trie, by doing the run in the grid from each cell.


time: O(s + n * m * 4^L) where s is the length of all the word of the input (i have to run through them to create all the trie), n and m are the width and the height of the grid. and L the longest word of the input. I'm going for each cell in worst case, run in 4 direction to try all the possibilities (in practice at most 3 we can't visite two time the same cell, so reducing the complexity to O(s + n * m * 3^L)).

space: O(s + L) we are going to create a trie in worst case of the size of the length of all the words, and i'm going to have in the call stack L call corresponding at the longest word of the input and so the height of the trie.
*/

private final static char VISITED = '#';
private final static int[][] DIRECTIONS = {{1,0},{-1, 0},{0, 1},{0, -1}};

public List<String> findWords(char[][] board, String[] words) {
	List<String> result = new ArrayList<>();
	TrieNode trie = this.initTrieNode(words);

	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board[row].length; col++) {
			this.dfs(board, row, col, trie, result);
		}
	}

	return result;
}


/*
["c","d"],
["b","b"]


[c]    [a]     [b]-x
[a]-x  [b]-x   [c]-x


ca,
ab
bc,
b
*/

private void dfs(char[][] board, int row, int col, TrieNode trie, List<String> result) {
	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}
	
	char letter = board[row][col];
    if(letter == VISITED ) {
		return;
	}
	TrieNode child = trie.children[letter - 'a'];
	if(child == null) {
		return;
	}


	board[row][col] = VISITED;
	
	if(child.word != null) {
		result.add(child.word);
		child.word = null;
	}


	for(int[] direction : DIRECTIONS) {
		this.dfs(board, row + direction[0], col + direction[1], child, result);
	}
	
	board[row][col] = letter;
}




private TrieNode initTrieNode(String[] words) {
	TrieNode trie =  new TrieNode();
	
	
	for(String word: words) {
		TrieNode trieCopy = trie;
		//tradeoff using toCharArray() instead of pointer and charAt(), more memory consuming but more maintainable
		for(char c: word.toCharArray()) {
			int index = c - 'a';
			if(trieCopy.children[index] == null) {
				trieCopy.children[index] = new TrieNode();	
			}
			trieCopy = trieCopy.children[index];
		}
		trieCopy.word = word;
	}
	

	return trie;
	
}


private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public String word = null;
	public TrieNode() {}
}

}