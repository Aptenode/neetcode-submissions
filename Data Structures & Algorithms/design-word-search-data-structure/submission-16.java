class WordDictionary {
    TrieNode start = new TrieNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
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

    public boolean search(String word) { 
        return this.dfs(start, word, 0);   
    }


    //do.
    //   ^

    // d
    //     o
    //         g -> X

    private boolean dfs(TrieNode node, String word, int index) {
        if (index == word.length()) {
            return node.endOfWord;
        }

        char c = word.charAt(index);

        if (c == '.') {
            for(TrieNode child : node.children) {
                if (child != null && dfs(child, word, index + 1)) {
                    return true;
                }
            }
        } else {
            if (node.children[c - 'a'] == null) {
                return false;
            }
            node = node.children[c - 'a'];
            return this.dfs(node, word, index + 1);
        }
        return false;
    }

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfWord = false;

        public TrieNode() {

        }
    }


}
