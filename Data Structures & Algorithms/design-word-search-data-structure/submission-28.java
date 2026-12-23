class WordDictionary {

/*
I'm going to use a TrieNode structure, and so with a prefix approach i'm going to resolve this. For the adding, i'm going to run through my word and construct my possibilities tree iteratively. For the searching i'm going to do it recursively, if i get a dot, i'm going to test, any combination of the trieNode structure.

time: O(n*26^n) where n is the length of the word, but because in the constraint we are limited two maximum two dot it's going to reduce the complexity to O(n*26^2) => O(n).
space: O(n) the length of the word, corresponding of the number of node in the trieNode structure, or because we are for the searching, running recursively, we are going to have the length of the word in the call stack.

*/

private TrieNode trie = new TrieNode();
private final static char BLANK = '.';

public WordDictionary() {

}

public void addWord(String word) {
	TrieNode tmp = trie;
	//tradeoff, more memory consuming than if we used pointers, with charAt() but more maintanable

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
	TrieNode trieCopy = trie;
	return this.dfs(word, 0, trieCopy);
}

/*

bac
  ^
.ac
 ^
[][b][][][][]
[a]
[c] -> x


*/

private boolean dfs(String word, int index, TrieNode trieCopy) {
	if(index == word.length()) {
		return trieCopy.isWord;
	}

	char letter = word.charAt(index);

	if(letter == BLANK) {
		for(int i = 0; i < trieCopy.children.length; i++) {
			if(trieCopy.children[i] != null && this.dfs(word, index + 1, trieCopy.children[i])) {
				return true;
			}
		}
	} else {
		if(trieCopy.children[letter - 'a'] == null) {
			return false;
		}
		return this.dfs(word, index + 1, trieCopy.children[letter - 'a']);
	}
	return false;
}


private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;
	public TrieNode() {}
}

}
