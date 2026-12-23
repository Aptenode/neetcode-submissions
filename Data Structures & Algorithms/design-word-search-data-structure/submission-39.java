class WordDictionary {
/*

I'm thinking of using Graph with TrieNode structure:

private final class TrieNode {
	TrieNode[] children = new TrieNode[26];	
	boolean isWord = false;

	public TrieNode() {}


}

I'm going for the add methode, to run through each char of the word, and insert a the children index, if no node already exist. At the end of the word i set the last to isWord true.

time: O(n) where n is the length of the input.
space: O(1) specificly we are not using additionnal space. However the space cost of the class it's at least of the size of all word Added in the data structure O(n).


For the search methode, we are using dfs to run through the string that we are looking for, with an index. We stop path when index == s.length() or if there is no node found for the current char. If there is a dot we are going to try with loop to run through all the curent node's children. And recursively contining path.

time: O(n*26^2) where n is the length of the word. Because of the constraint we know that we are going to run at least 2 time on all the children if 'dot' is present so reducing complexity from O(n*26^n) => O(n*26^2) => O(n)

space: O(n) where n is the length of the string and in worst case corresponding to the nb of call in the callstack.
*/

private final static char BLANK = '.';
private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;
private TrieNode trie = new TrieNode();

public WordDictionary() {

}

/*
a - a = 97 - 97 = 0

abc
  ^

[a][][][]...
[][b][][]...
[][][c-x][d-x]...
*/

public void addWord(String word) {
	TrieNode tmp = trie;

	// tradeoff instead using pointer with charAt it more memory consuming but avoid pointer manipulation error.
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
	TrieNode tmp = trie;
	return this.dfs(word, 0, tmp);
}


/*

a..
   ^

[a][][][]...
[][b][][]...
[][][c-x][d-x]...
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


private final class TrieNode {
	public TrieNode[] children = new TrieNode[26];	
	public boolean isWord = false;

	public TrieNode() {}


}
}