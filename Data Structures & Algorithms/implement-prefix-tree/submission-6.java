class PrefixTree {

TrieNode start = new TrieNode();

public PrefixTree() {
        
}



//time: O(n), where n is the length of my word
//space: O(n), where n corresponding to each node of my TrieNode based on the lenght of the word
public void insert(String word) {
	TrieNode tmp = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if (tmp.children[index] == null) {
			tmp.children[index] = new TrieNode();
		}
		tmp = tmp.children[index];
	}
	tmp.endOfWord = true;
}

//do

// d
// 	o
// 		j
// 		g

//time: O(n) where n is the length of the word
//space: O(1) we are note storing anything, instead globally the TrieNode object (counted in the insert methode space complexity)
public boolean search(String word) {
	TrieNode tmp = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if (tmp.children[index] == null) {
			return false;
		}
		tmp = tmp.children[index];
	}
	
	return tmp.endOfWord;
}

//time: O(n) where n is the length of the word
//space: O(1) we are note storing anything, instead globally the TrieNode object (counted in the insert methode space complexity
public boolean startsWith(String prefix) {
	TrieNode tmp = start;

	for(char c : prefix.toCharArray()) {
		int index = c - 'a';
		if (tmp.children[index] == null) {
			return false;
		}
		tmp = tmp.children[index];
	}
	
	return true;
}


private static class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public boolean endOfWord = false;

	public TrieNode() {
	}
}
}
