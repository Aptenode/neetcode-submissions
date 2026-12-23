class PrefixTree {

/*
I'm thinking of using a TrieNode structure. I'm going to generate a combination tree. And so from here i'm going to navigate through the word and check if there is nodes corresponding to each letter. And if it a word or not a word.

time: O(n) where n is the length of the word. and so for insert, i'm going to create a node for each letter. And in case of searching, i'm going to run through each letter of my word and try to find the associated nodes in the trieNode structure.
space: O(n) whe are going to create any node that we have letters for the insertion. And so for the searching, i'm going to run through the lenght of the word so still O(n)
*/

private TrieNode trie = new TrieNode();

public PrefixTree() {
        
}

/*
dog
  ^
doc
  ^

trie
	[d]
	[o]
tmp	[g]
*/

public void insert(String word) {
	
	//tradeoff to choose toCharArray that cost o(n) in memory but avoid using pointer and so more maintenable
	
	TrieNode tmp = trie;
	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}
	tmp.isWord = true;
}


/*
dog
  ^
doc
  ^
do
 ^
trie
	[d]
	[o]
tmp	[g][c]-> X
*/

public boolean search(String word) {
	TrieNode tmp = trie;

	for(char c: word.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			return false;
		}
		tmp = tmp.children[index];
	}
	return tmp.isWord;
}

public boolean startsWith(String prefix) {
	TrieNode tmp = trie;
	
	for(char c: prefix.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			return false;
		}
		tmp = tmp.children[index];
	}
	return true;
}

private final class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;

	public TrieNode() {}
}
}