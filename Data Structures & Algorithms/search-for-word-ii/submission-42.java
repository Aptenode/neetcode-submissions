class Solution {

/*


board = [
  ["a","b","c","d"],
  ["s","a","a","t"],
  ["a","c","k","e"],
  ["a","c","d","n"]
],

"bat","cat","back"

[.,b,c,.]
[a,.,.,.]
[.,.,.,...t-X,]

time: O(s+n*m*4^l) s=length of all word, n=matrix width m= matrix height,l=longest word in dico
space: O(s+l)

*/

private final char VISITED = '#';
private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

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
board = [
  ["a","#"]
  ["b","b"]
],

"bab","cab","ba"

[.,b,c,.]
[a-x,.,.,.]
[.,b-x,.,...,]


*/

private void dfs(char[][] board, int row, int col, TrieNode trie, List<String> result) {
	if(row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
		return;
	}
	char c = board[row][col];
	if(c == VISITED) {
		return;
	}	
	
	TrieNode child = trie.children[c - 'a'];

	if(child == null) {
		return;
	}
	
	if(child.word != "") {
		result.add(child.word);
        child.word = "";
	}

	board[row][col] = VISITED;

	for(int[] direction: DIRECTIONS) {
		this.dfs(board, row + direction[0], col + direction[1], child, result);
	}

	board[row][col] = c;
}


/*
cat, back, ...
     ^

[.,b,c,.]
[a,.,.,.]
[.,.,c,...t-X,]
[.,.,...k-X,]
*/

private TrieNode initTrieNode(String[] words) {
	TrieNode trie = new TrieNode();
	for(String word: words) {
		TrieNode tmp = trie;
		for(char c : word.toCharArray()) {
			int index = c - 'a';

			if(tmp.children[index] == null) {
				tmp.children[index] = new TrieNode();
			} 

			tmp = tmp.children[index];
		}
		tmp.word = word;
	}
	return trie;
}

private final class TrieNode {
	TrieNode[] children = new TrieNode[26];
	String word = "";
	
	public TrieNode() {
	}
	
}

}
