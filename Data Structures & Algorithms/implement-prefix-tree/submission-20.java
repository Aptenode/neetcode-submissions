class PrefixTree {

/*     
    time: O(n)
    space: O(n)

    aab
     [a]
     /
   [a..............]
    |
   [.b-x.............]

    TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
        public TrieNode() {
        }
    }

*/


private final boolean VALIDE = true;
private final boolean INVALIDE = false;
TrieNode trie = new TrieNode();

public PrefixTree() {
        
}

/*
    time: O(n)
    space: O(1) auxiliary space

    aab
    aa
    ^
   [a]
    |
   [a-x..............]
    |
  [.b-x.............]

*/
public void insert(String word) {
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
    time: O(n)
    space: O(1) auxiliary space
*/

public boolean search(String word) {
	TrieNode tmp = trie;
	return searchDfs(word, 0, tmp);
}

/*
    aab
    aa
    z
    ^
    012
   [a.......]
    |
   [a..............]
    |
  [.b-x.............]

*/

private boolean searchDfs(String word, int index, TrieNode trieCopy) {
	if(index ==  word.length()) {
		return trieCopy.isWord;
	}

	char c = word.charAt(index);
	TrieNode child =  trieCopy.children[c - 'a'];
	if(child == null) {
		return INVALIDE;
	}

	return searchDfs(word, index + 1, child);
}


/*
    time: O(n)
    space: O(1) auxiliary space


    aab
    aa
    z
    ^
    012
   [a.......]
    |
   [a..............]
    |
  [.b-x.............]
*/
public boolean startsWith(String prefix) {
	TrieNode tmp = trie;
	return startsWithDfs(prefix, 0, tmp);
}
private boolean startsWithDfs(String prefix, int index, TrieNode trieCopy) {
	if(index == prefix.length()) {
		return VALIDE;
	}

	char c = prefix.charAt(index);
	
	TrieNode child = trieCopy.children[c - 'a'];
	if(child == null) {
		return INVALIDE;
	}

	return startsWithDfs(prefix, index + 1, child);
	
}




private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
        public TrieNode() {
	}
}
}
