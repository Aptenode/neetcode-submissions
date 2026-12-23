class PrefixTree {

private TrieNode start = new TrieNode();

public PrefixTree() {
}


//dog
// ^

// []
// 	[null, null, null, [d, isEnd=false], ..., null] 
// 		[d]isEnd=false
// 			[null, null, null, [o, isEnd=false], ..., null] 

// sd
public void insert(String word) {
	TrieNode dummy = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(dummy.children[index] == null) {
			dummy.children[index] = new TrieNode();
		}
		dummy = dummy.children[index];
	}
	dummy.isEndOfWord = true;
}

//do
//dog
// ^


public boolean search(String word) {
	TrieNode dummy = start;

	for(char c : word.toCharArray()) {
		int index = c - 'a';
		if(dummy.children[index] == null) {
			return false;
		}
		dummy = dummy.children[index];
	}

	return dummy.isEndOfWord;
}

public boolean startsWith(String prefix) {
	TrieNode dummy = start;

	for(char c : prefix.toCharArray()) {
		int index = c - 'a';
		if(dummy.children[index] == null) {
			return false;
		}
		dummy = dummy.children[index];
	}
	return true;
}







class TrieNode {

public TrieNode[] children = new TrieNode[26];
public boolean isEndOfWord = false;

public TrieNode() {
}

}
}