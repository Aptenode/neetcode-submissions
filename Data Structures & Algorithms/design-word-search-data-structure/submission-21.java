class WordDictionary {
	TrieNode start = new TrieNode();


public WordDictionary() {

}


//time: O(n), where n is the length of my word
//space: O(n) we stock n node for TrieNode corresponding to the length of the word
public void addWord(String word) {
	TrieNode tmp = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}

	tmp.endOfWord = true;
}





public boolean search(String word) {
	return this.dfs(start, word, 0);	
}

//day
//.ay
//012 //index=0

// d
// m
// b
// 	a
// 		y

//time: O(n*26^2), where n is the length of my word and for worst case with two dot i have to run tow time 26 time to each children. 
//space: O(n) , where O(h)is the heigh of my trie, and I running recursively to each letter of my word,
private boolean dfs(TrieNode node, String word, int index) {
	if(index == word.length()) {
		return node.endOfWord;
	}


	char c = word.charAt(index);
	if (c == '.') {
		for(TrieNode child: node.children) {
			if (child != null && dfs(child, word, index + 1)) {
				return true;
			}
		}	
	} else {
		if (node.children[c - 'a'] == null) {
			return false;
		}
		return dfs(node.children[c - 'a'], word, index + 1);
	}
	return false;
}


private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean endOfWord = false;

	public TrieNode() {
	}
}
}


