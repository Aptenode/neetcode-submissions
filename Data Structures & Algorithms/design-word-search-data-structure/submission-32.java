class WordDictionary {

/*

I'm thinking of using a TrieNode structure, to be able to store each node and search efficiently.
For the add 'im going to add each char to the trieNode, if the char Exist I'm not going to do anything, if not i creating a new node. At the last node, i tag it as the end of a word.
For the searching, i'm going to do it recursively. I going to use an index on the string that we are looking for. If we reach the end, i return if it's an word or not.
For the nominal case, i juste recursively by doing +1 at the index to run through the string. If we meet a '.' we are going to try each possibilities for the 26 nodes and so we are going to iteratively run througth the 26 children.


addWord time: O(n), where n is the length of the word as input.
addWord space: O(n), I'm going to store each char as the node of the trieNode structure.

search time: O(n), where n is the length of the string that we are looking for. Because of the constrain we can not have more than 2 dots so the complexity would have been 26^2 so it's fix, but without i would have been in worst case 26^n. All of that reducing the complexity to O(n).

search space: O(n), where n corresponding of the number of node in the TrieNode structure, so in worst case to length of the longest word. In addtition n corresponding also to the number of call in the call stack.


*/

private TrieNode trie = new TrieNode();
private final static char BLANK = '.';
public WordDictionary() {

}

/*
aba
^
[a,null,...]
[null,b,...]
[a->X,null,...]
*/

public void addWord(String word) {
	TrieNode tmp = trie;	

	//tradeoff, using toCharArray instead of pointer, memory consuming but more readeable and maintainable
	
	for(char c: word.toCharArray()) {
		int index = c - 'a';
	
		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}

		tmp = tmp.children[index];
	}

	tmp.isWord = true;
}

public boolean search(String word) {
	TrieNode tmp = trie;	
	return this.dfs(word, 0, trie);
}

/*
.ba
^
012

[a,null,...]
[null,b,...]
[a->X,null,...]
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
		int currentIndex = c - 'a';
		if(node.children[currentIndex] == null) {
			return false;
		}
		return this.dfs(word, index + 1, node.children[currentIndex]);
	}

	return false;
}


private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;

	public TrieNode() {}
}

}











