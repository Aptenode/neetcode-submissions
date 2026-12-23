class Solution {

/*
neetcode  wordDict = ["neet","code"]
                        ^
aaaaa ["a", "aa"]
        n   e   e   t   c   o   d   e
                    ^
                         
  -1    0   1   2   3   4   5   6   7

   .    .   .   .   t   .   .   .   t   

O(d^s/min(d)) => O(n*m)
time: O(n*m)
space: O(n)

*/


private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean wordBreak(String s, List<String> wordDict) {
	Boolean[] cache = new Boolean[s.length()];
	
	return this.dfs(s, s.length() - 1, wordDict, cache);
	
}


private boolean dfs(String s, int index, List<String> wordDict, Boolean[] cache) {
	if(index < 0) {
		return VALIDE;
	}


	if(cache[index] != null) {
		return cache[index];
	}


	for(String word: wordDict) {
		int start = index - word.length();
		if(!s.startsWith(word, start + 1)) {
			continue;
		}
		if(this.dfs(s, start, wordDict, cache) == VALIDE) {
			cache[index] = VALIDE;
			return cache[index];
		}
	}

	
	cache[index] = INVALIDE;
	
	return cache[index];

}
}
