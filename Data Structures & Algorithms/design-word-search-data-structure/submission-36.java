class WordDictionary {

/*

I'm thinking of graph and TrieNode structure. So i'm gonna use the Following impl of TrieNode:

private final class TrieNode {

	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;

	public TrieNode() {}

}

So for adding a word to the structure we just need to run through the word char by char and adding them to the TrieNode.

in terme of complexity for the addWord function it's:

time: O(n) where n is the number of letter of the word we try to add.
space: O(1) individualy the cost of the function is Nothing, however the whole class is going to store the each letter of each word so O(n). 


For the searching, i'm thinking of using recursivity, with dfs. I'm going to move with an index on the looking word. Each char i'm checking if it's a '.' if it is i have to run through all the child of the current TRieNode node, if there is Nothing, i stop the path if there one or other recursively i'm continueing the path.
If its not a dot but a letter i'm checking if there an TrieNode node associated to recursively continuing the path.
If i'm reaching the end of the word with the index, i'm returning if the current TRieNode node is the end of a word to.

and so the search complexity is:


time: O(n*26^2) where n is the number of letter, we are running through all of them recursivelyk. And We can have at most 2 '.' that force us to run through all the children of the current node 2 time in worst case. But because it's fixe constraint of 2 '.' instead of getting O(n*26^n) we can reduce it to O(n).

space: O(n) we are recursively going to have in the call stack n call.


*/


private final static char BLANK = '.';
private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;

private TrieNode trie = new TrieNode();


public WordDictionary() {

}

/*

   abce
   ^
   ac

[a]
[ ][b][c-x]
[ ][ ][c]
[ ][ ][ ][ ][e-x]
*/

public void addWord(String word) {
	TrieNode tmp = trie;
	//tradeoff memory consuming, creating an array in the JVM but mor maintainable and avoid pointers manipulation with charAt()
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
	return this.dfs(word, 0, tmp);
}

/*

   [abce,ac]

abc.
   ^



[a]
[ ][b][c-x]
[ ][ ][c]
[ ][ ][ ][ ][e-x]
*/


private boolean dfs(String word, int index, TrieNode node) {
	if(index == word.length()) {
		return node.isWord;
	}

	char currentChar = word.charAt(index);
	if(currentChar == BLANK) {
		for(int i = 0; i < node.children.length; i++) {
			TrieNode child = node.children[i];
			if(child != null && this.dfs(word, index + 1, child) == VALIDE) {
				return VALIDE;
			}
		}
	} else {
		int childIndex = currentChar - 'a';
		TrieNode child = node.children[childIndex];
		
		if(child == null) {
			return INVALIDE;
		}

		return this.dfs(word, index + 1, child);
	}

	return INVALIDE;
}


private final class TrieNode {

	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;

	public TrieNode() {}

}

}