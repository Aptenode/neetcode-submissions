class WordDictionary {


/*


private final class TrieNode {

	public TrieNode[] children = new TrieNode[26];
	public boolean isWord = false;

	public TrieNode() {}
}


word1=day
word2=dab
word3=da



[.,.,.,d,.,.,.,...,.]
[a-x,.,.,.,.,.,.,...,.]
[.,b-x,.,.,.,.,.,...,y-x,.]


addWord time: O(n)
addWord space: O(1) for auxiliary space, and O(n) for total space.


search time: O(n*2^26) => O(n)
search space: O(n) for auxiliary space nb call in the call stack.
*/

private final static char BLANK = '.';
private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;

private TrieNode trie = new TrieNode();

public WordDictionary() {

}


/*

word1=day
        ^
word2=dab
word3=da



[.,.,.,d,.,.,.,...,.]
[a-x,.,.,.,.,.,.,...,.]
[.,b-x,.,.,.,.,.,...,y-x,.]

*/

public void addWord(String word) {
	TrieNode tmp = trie;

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

word=d.x
       ^
     012



[.,.,.,d,.,.,.,...,.]
[a-x,.,.,.,.,.,.,...,.]
[.,b-x,.,.,.,.,.,...,y-x,.]

*/

private boolean dfs(String word, int index, TrieNode trie) {
	if(index == word.length()) {
		return trie.isWord;
	}

	char c = word.charAt(index);
	
	if(c == BLANK) {
		for(int i = 0; i < trie.children.length; i++) {
			TrieNode child = trie.children[i];
			if(child != null && this.dfs(word, index + 1, child) == VALIDE) {
				return VALIDE;
			}
		}	
	} else {
		TrieNode child = trie.children[c - 'a'];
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
