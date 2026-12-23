class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        TrieNode start = this.instanciateTrieNode(words);

        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                this.dfs(board, row, col, start, result);
            }
        }

        return result;
    }

    private void dfs(char[][] board, int row, int col, TrieNode node, List<String> result) {
        if (node == null) {
            return;
        }
        
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
            return;
        }
        char c = board[row][col];
        if (c == '#') {
            return;
        }
        if (node.children[c - 'a'] == null) {
            return ;
        }
        
        if (node.children[c - 'a'].word != null) {
            result.add(node.children[c - 'a'].word);
            node.children[c - 'a'].word = null;
        }
        char svg = board[row][col];
        board[row][col] = '#';
        this.dfs(board, row + 1, col, node.children[c - 'a'], result);
        this.dfs(board, row - 1, col, node.children[c - 'a'], result);
        this.dfs(board, row, col + 1, node.children[c - 'a'], result);
        this.dfs(board, row, col - 1, node.children[c - 'a'], result);
        board[row][col] = svg;
    }



    private TrieNode instanciateTrieNode(String[] words) {
        TrieNode start = new TrieNode();
        
        for(String word : words) {
            TrieNode tmp = start;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (tmp.children[index] == null) {
                    tmp.children[index] = new TrieNode();
                }
                tmp = tmp.children[index];
            }
            tmp.word = word;
        }
        return start;
    } 

    private static class TrieNode {
        public TrieNode[] children = new TrieNode[26];
        public String word;
        public TrieNode() {

        } 
    }
}
