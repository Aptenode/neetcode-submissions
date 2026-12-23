class Solution {
/*     
    time: O(s*m*n)
    space: O(m*n)
*/

    private TrieNode trie = new TrieNode();
    private final char VISITED = '#'; 
    private final int[][] DIRECTIONS = {{0,1},{0,-1},{1,0},{-1,0}};

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
    
        initTrieNode(words);

        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                dfs(board, row, col,  board.length, board[row].length, result, trie);
            }
        }

        return result;
    }

    /*
    
        [a.....]
        [ab....]
        [a-x.....]

        [#,b,a]
        [a,a,d]

    ("ab")
    */

    private void dfs(char[][] board, int row, int col, int rowLimit, int colLimit, List<String> result, TrieNode copyTrie) {
        if(row < 0 || row >= rowLimit || col < 0 || col >= colLimit ) {
            return;
        }
        char cell = board[row][col];
        if(cell == VISITED) {
            return;
        }

        TrieNode child = copyTrie.children[cell - 'a'];
        if(child == null) {
            return;
        }

        board[row][col] = VISITED;

        if(child.word != null) {
            String word = child.word;
            result.add(word);
            child.word = null;
        }    

        for(int[] direction: DIRECTIONS) {
            dfs(board, row + direction[0], col + direction[1], rowLimit, colLimit, result, child);
        }      
        
        board[row][col] = cell;
    }

    /*
        aaa
        ab

        [a.....]
        [ab-x....]
        [a-x.....]
    */

    private void initTrieNode(String[] words) {
        for(String word : words) {
            TrieNode tmp = trie;
            for(char c : word.toCharArray()) {
                int index = c - 'a';
                if(tmp.children[index] == null) {
                    tmp.children[index] = new TrieNode();
                }
                tmp = tmp.children[index];
            }
            tmp.word = word;
        }
    }

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
        TrieNode(){}
    }
    
}


