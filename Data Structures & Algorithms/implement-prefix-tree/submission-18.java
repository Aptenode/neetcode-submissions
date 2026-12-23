class PrefixTree {


/*
I'm gonna use the TrieNode data structure

private final class TrieNode {
	public TrieNode[] children = new TrieNode[26]; 
	public boolean isWord = false;

	public TrieNode() {}

}


for insert, i'm thinking of running through the word, and each is going to be insert in the TrieNode data structure. If each char already exist we Don't erase the node. At the end we set the last node as the end of the word.

time O(n) where n is the length of the input array that we are going to run through once
space: O(1) we are not going to use any additionnal data structur instead of primitive variable.

for search i'm thinking of running recursively through the trie and the string with an index, and each time check if the char is a node of the trie. At the end of the word i have to return if this is the end of a word or not.

time: O(n) where n is the length of the word we are going to run through all char once, and associate node of the trie once too.

space: O(1) we are not going to use any additionnal data structur instead of primitive variable.

for startWith we are going to do the same that for search but at the end return true if or if not the node is the end of a word or not.

time: O(n) where n is the length of the word we are going to run through all char once, and associate node of the trie once too.

space: O(1) we are not going to use any additionnal data structur instead of primitive variable.

*/


private TrieNode trie = new TrieNode();

public PrefixTree() {
        
}

/*
abd
 ^

[a][][][][][]
[][b][][][][]
[][][][d-x][][]

*/

public void insert(String word) {
	TrieNode copy = trie;
	
	//tradeoff using toCharArray instead of charAt, but seams more understoodable 
	//but more memory consuming (O(1) vs O(n) space)
	for(char c : word.toCharArray()) {
		int index = c - 'a';

		if(copy.children[index] == null) {
			copy.children[index] = new TrieNode();
		}

		copy = copy.children[index];	
	}

	copy.isWord = true;
}

/*
abd
abg
ab
 ^

[a][][][][][]
[][b][][][][]
[][][][d-x][][]

*/

public boolean search(String word) {
	TrieNode copy = trie;

	for(int i = 0; i < word.length(); i++) {
		char c  = word.charAt(i);
		int index = c - 'a';
		TrieNode child = copy.children[index];
		if(child == null) {
			return false;
		}

		copy = child;
	} 

	return copy.isWord;
}

private boolean searchDfs(String word, int index, TrieNode node) {
	if(index == word.length()) {
		return node.isWord;
	}

	char c = word.charAt(index);

	TrieNode child = node.children[c - 'a'];

	if(child == null) {
		return false;
	}

	return this.searchDfs(word, index + 1, child);
}

public boolean startsWith(String prefix) {
	TrieNode copy = trie;
	return this.startsWithDfs(prefix, 0, copy);
}


/*
abd
abg
ab
 ^

[a][][][][][]
[][b][][][][]
[][][][d-x][][]

*/

private boolean startsWithDfs(String word, int index, TrieNode node) {
	if(index == word.length()) {
		return true;
	}

	char c = word.charAt(index);
	TrieNode child = node.children[c - 'a'];
	if(child == null) {
		return false;
	}

	return this.startsWithDfs(word, index + 1, child);
}


private final class TrieNode {
	public TrieNode[] children = new TrieNode[26]; 
	public boolean isWord = false;

	public TrieNode() {}

}

}