class PrefixTree {
    TrieNode start = new TrieNode();
    


public PrefixTree() {
}

public void insert(String word) {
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
    TrieNode tmp = start;

    for(char c : word.toCharArray()) {
        int index = c - 'a';
        if(tmp.children[index] == null) {
            return false;
        }
        tmp = tmp.children[index];
    }

    return tmp.endOfWord;
}


public boolean startsWith(String prefix) {
    TrieNode tmp = start;

    for(char c : prefix.toCharArray()) {
        int index = c - 'a';
        if(tmp.children[index] == null) {
            return false;
        }
        tmp = tmp.children[index];
    }

    return true;
}



private static class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean endOfWord = false;

    public TrieNode() {
    }
}


}