class WordDictionary {


/*
I'm thinking of using TrieNode data structure.

class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;
	public TrieNode() {}

}

For the add methode we are going to run through each char of the input string. and insert a new node a the specific index if its not already present, and move through the TrieNode and the string. At the end we tag the last node/char as a end of word.


time: O(n) where n is the length of the input. We are going to run through each letter once.
space: O(1) we are not going to use additionnal data structure for the method. Aside the class is going to store at the end all the chars in the TrieNode and so it's going to cost O(V) or O(n) space.

For the search methode we are going to run through the string recursively with an index, until we reach the end of the word.
If we find the word we can return true, false otherwise. Each time we are going to check if this is a '.' or a letter. If it's a dot we have to run through all the node's children and try recursively each path that is going to cost O(26^n) where n is the length of the word. The constrains of the challenge limit the number of '.' to 2 so it's reducin the cost to O(26^2 + n) and so because of that we can reduce the time complexity to  O(n). If there is no '.' we juste continue exploring the path and return true if we find the word at the end.

time:  O(n)
space: O(n) we are going to have in the call stack n call because of the recursivity. 


*/


private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;
private final static char BLANK = '.';

private TrieNode trie = new TrieNode();

public WordDictionary() {

}

/*

abd
abc
ddd
^
[a][][][][][]
[][b][][][][]
[][][c-x][d-x][][]

*/


public void addWord(String word) {
	TrieNode copy = trie;
	
	//tradeoff using pointer is less memory consuming but less maintainable and risk generate pointer error.
	
	for(char c : word.toCharArray()) {
		int index = c - 'a';

		if(copy.children[index] == null) {
			copy.children[index] = new TrieNode();
		}
		copy = copy.children[index];
	}

	copy.isWord = true;
}

public boolean search(String word) {
	return this.dfs(word, 0, trie);
}


/*

abd
abc
ddd
ab.
abc.
   ^
[a][][][][][]
[][b][][][][]
[][][c-x][d-x][][]

*/


private boolean dfs(String word, int index, TrieNode node) {
	if(index == word.length()) {
		return node.isWord;
	}

	char c = word.charAt(index);
	if(c == BLANK) {
		for(int i = 0; i < node.children.length; i++) {
		TrieNode child = node.children[i];
			if(child != null && this.dfs(word, index + 1, child) == VALIDE) {
				return VALIDE;
			}	
		}
	} else {
		TrieNode child = node.children[c - 'a'];
		if(child == null) {
			return INVALIDE;	
		}
		return this.dfs(word, index + 1, child);
	}

	return INVALIDE;
}

final private class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;
	public TrieNode() {}

}
}