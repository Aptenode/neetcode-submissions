class WordDictionary {


/*
	I'm thinking of prefix Search, and for that using a TrieNode structur based on the alphabet of 26 chars.
	For the insertion, i'm thinking of running through the string and construct the TrieNode tree iteratively.
	For the searching, i'm thinking of a recursive approach, and so if i'm gonna be on a '.', i will have to try all possibilities.

	//addWord
	time: O(n) where n is the length of the input to insert.
	space: O(n) where n is the number of letter so the number of node used in the TrieNode.

	//search
	time: O(n) where n is the length of the word in input, and in worst case when we meet at most 2 dot, we have to run through all the edges of the vertex, so it's O(26^n) => with constraint two  O(26^2) so fixe that reduce the complexity to O(n);
	space: O(n) corresponding to the length of the string, and so the number of call in the call stack.

*/

private final static char BLANK = '.';
private TrieNode trie = new TrieNode();

public WordDictionary() {

}

public void addWord(String word) {
	TrieNode tmp = trie;
	
	//tradeoff of using toCharArray over charAt, more maintainable but more memory consuming
	
	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}

	tmp.isWord = true;
}

public boolean search(String word) {
	if(this.dfs(word, 0, trie)) {
		return true;
	}

	return false;
}


/*
abc
.bc
  ^
012
[a] 
[ ][b]<
[ ][][c] -> X
*/

private boolean dfs(String word, int index, TrieNode node) {
	if(index == word.length()) {
		return node.isWord;
	}

	char c = word.charAt(index);

	if(c == BLANK) {
		for(int i = 0; i < node.children.length; i++) {
			if(node.children[i] != null && this.dfs(word, index + 1, node.children[i])) {
				return true;
			}
		}
	
	} else {
		if(node.children[c - 'a'] == null) {
			return false;
		}
		return this.dfs(word, index + 1, node.children[c - 'a']);
	}

	return false;

}




private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;
	public TrieNode() {}
}

}

























