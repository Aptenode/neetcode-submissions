class WordDictionary {
	private final static char TAG = '.';
	private TrieNode start = new TrieNode();

public WordDictionary() {

}



//aba, abac
//        ^

// a
// 	b
// 		a -> true
// 			c
//time: O(n) where n is the length of the input word
//space: O(n) where toCharArray is creating an array of the length of the input word.
public void addWord(String word) {
	TrieNode tmp = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';

		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}
	tmp.endOfWord = true;
}


//ab.
//  ^

// a
// 	b
// 		a -> true
// 			c -> true
// 			c
//time: O(L * 26^2) where L corresponding of the length of the word, we can only have 2 '.' tag, else if it would have been O(26^L)
//space: O(L) where L is equal of the length of the input word in the call stack.
public boolean search(String word) {
	return this.dfs(word, 0, start);	
}

private boolean dfs(String word, int index, TrieNode node) {
	if (index == word.length()) {
		return node.endOfWord;
	}
	
	char c = word.charAt(index);
	if(c == TAG) {
		for(TrieNode child : node.children) {
			if(child != null && dfs(word, index + 1, child)) {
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


final static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean endOfWord = false;


	public TrieNode() {
	}
}

}
