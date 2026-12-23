class WordDictionary {


/*     
    addWord time: O(n)
    addWord space: O(1) auxiliary space
    search time: O(N*26^2) = O(N) "." limit to 2 max.
    search space: O(N)

*/
private final int NB_LETTERS = 26;
private final char BLANK = '.';
private TrieNode trie = new TrieNode();


public WordDictionary() {

}


/*
	ada
         ^
 [a......]
 [.b.....]
 [a-x......]

*/
public void addWord(String word) {
	TrieNode tmp = trie;
	
	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}
	tmp.isEndOfWord = true;
}



public boolean search(String word) {
	TrieNode copy = trie;

	return dfs(word, 0, copy);
}

/*
	aba
	 ^
	ab
	ada
	a.a
         ^
        
 [a......]
 [.b.....]
 [a-x......]

*/

private boolean dfs(String word, int index, TrieNode trieCopy) {
	if(index == word.length()) {
		return trieCopy.isEndOfWord;
	}

	char current = word.charAt(index);
	
	if(current == BLANK) {
		for(int i = 0; i < NB_LETTERS; i++) {
			TrieNode child = trieCopy.children[i];
			if(child != null && dfs(word, index + 1, child)) {
				return true;
			}
		}
	} else {
		int currentIndex = current - 'a';
		TrieNode child = trieCopy.children[currentIndex];
		if(child == null) {
			return false;
		}
		return dfs(word, index + 1, child);
	}

	return false;
}

private final class TrieNode {
	TrieNode[] children = new TrieNode[26];
	boolean isEndOfWord = false;	

	public TrieNode() {}
}

}
