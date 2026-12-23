class Solution {
     

     /*
     
     I'm thinking of using topological sort with graph.

     Register all the dictionary as TrieNode with the following definition

     TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
        public TrieNode() {}
     }
     
     After registering the dico as graph.

     We can with a pointer, try to run through the string, for each value so char behind the index, try to run through the graph. When reaching the end of a word, we can start again from the begining of the graph. 
     if we reach the end of the input string we can return true, else if we can return false.
    time: O(V+s*26*V), where V is the number of Vertex/node of the graph TrieNode we init it, after that we have to run through the s string, and for each char we have to try each TrieNode path.
    We can reduce it to  O(V+s*V) because of the restriction of lowercase usage.
    space: O(s + V ) we are going to have in worst case the length of the string has call in the call stack due to recursivity. In addition we are going to store the trie Node  in addition we are going to have the height of wordDict store in the TrieNode structure

    Can i do better ?
     I'm trying to find somthing more optimized. Using DP for instance but i dont' find possibilities.
     Brut force approach, with one main loop moving index from the s string, and nested loop, running on dicto.
     So it's not better.

     I only see topologic sort now.
     That the only only allowing us to not running again and again on wordDic input
     
     */

    private final static int VALIDE = 1;
    private final static int INVALIDE = 0;

    public boolean wordBreak(String s, List<String> wordDict) {
        int[] cache = new int[ s.length()];
        Arrays.fill(cache, -1);

        int result = this.dfs(s, 0, wordDict, cache);

        return result == VALIDE;
    }

   /*
   ["ape","neet","pipi"] s=neetcode
                  ^ 
      n  e  e  t  c  o  d  e
                  ^
      0  1  2  3  4  5  6  7

ch=  -1 -1 -1 -1 -1 -1 -1 -1
   */

    private int dfs(String s, int index, List<String> wordDict, int[] cache) {
        if(index == s.length()) {
            return VALIDE;
        }

        if(index > s.length()) {
            return INVALIDE;
        }

        if(cache[index] != -1) {
            return cache[index];
        }

        for(String word: wordDict) {
            if(index + word.length() <= s.length() && !word.equals(s.substring(index,  index + word.length()))) {
                continue;
            }
            if(this.dfs(s, index + word.length(), wordDict, cache) == VALIDE) {
                return VALIDE;
            }

        }
        
        cache[index] = INVALIDE;
        return cache[index];
    }
}
