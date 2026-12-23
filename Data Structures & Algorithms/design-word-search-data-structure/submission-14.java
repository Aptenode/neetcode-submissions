class WordDictionary {
    TrieNode start = new TrieNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
        TrieNode tmp = start;

        for(char c: word.toCharArray()) {
            int index = c - 'a';
            if (tmp.children[index] == null) {
                tmp.children[index] = new TrieNode();
            }
            tmp = tmp.children[index];
        }

        tmp.endOfWord = true;
    }

    // d
    // .   o  
    // .   .   g X
    // .   .   .
    //dog
    //do.
    public boolean search(String word) {
        return this.dfs(start, word, 0);
    }


    private boolean dfs(TrieNode root, String word, int index) {
       if (index == word.length()) {
            return root.endOfWord;
       }
        char c = word.charAt(index);
        
        if (c == '.') {
            for(TrieNode child : root.children) {
                if (child != null && dfs(child, word, index + 1)) {
                    return true;
                }
            }
        } else {
            if (root.children[c - 'a'] == null) {
                return false;
            }
            return dfs(root.children[c - 'a'], word, index + 1);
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
