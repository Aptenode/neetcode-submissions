class Solution {

/*

neetcode  wordDict = ["net","code"]


        n  e  e  t  c  o  d  e
                 ^
        0  1  2  3  4  5  6  7 

time:O(n*m) where n is the length of word and m the size of the dico
space: O(n)

*/

private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;


public boolean wordBreak(String s, List<String> wordDict) {
	Boolean[] cache = new Boolean[s.length()];

	return this.dfs(s, s.length() - 1, wordDict, cache);
}


/*

neetcode  wordDict = ["neet","code"]


        n  e  e  t  c  o  d  e
                 2           1
        0  1  2  3  4  5  6  7 

        .  .  .  .  .  .  .  .
*/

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

		boolean tmp = this.dfs(s, start, wordDict, cache);
		if(tmp == VALIDE) {
			cache[index] = VALIDE;
			return cache[index];
		}	
	}

	cache[index] = INVALIDE;
	return cache[index];
}

}
