class Solution {

/*
  a a a a a   , "a", "aa"

Input: s = "neetcode", wordDict = ["neet","cod"]


        n  e  e  t  c  o  d  e
                             ^
        0  1  2  3  4  5  6  7                    


time: O(n * m)) where n is the length of the word and m is the dico size.
space: O(n)

*/

private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;

public boolean wordBreak(String s, List<String> wordDict) {
	Boolean[] cache = new Boolean[s.length()];

	return this.dfs(s, s.length() - 1, wordDict, cache);   
}

/*
Input: s = "neetcode", wordDict = ["neet","code"]


        n  e  e  t  c  o  d  e
                             ^
        0  1  2  3  4  5  6  7

        .  .  .  t  .  .  .  t       
*/

private boolean dfs(String s, int index, List<String> wordDict, Boolean[] cache) {
	if(index < 0) {
		return VALIDE;
	}
	
	if(cache[index] != null) {
		return cache[index];
	}

	for(String word: wordDict) {
		int current = index - word.length();
		if(!s.startsWith(word, current + 1)) {
			continue;
		}
		if(this.dfs(s, current, wordDict, cache) == VALIDE) {
			cache[index] = VALIDE;
			return cache[index];
		}
	}
	cache[index] = INVALIDE;

	return cache[index];
}
}
