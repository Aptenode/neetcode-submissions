class Solution {

/*

I'm thinking of DP with First a top down approach so with dfs. with an index we are going to run trough the word, and each time try to find if each word of the wordDict exist. If it exist we can continue the path else we stop.
And so we return true when index == s.length(). time: O(s*m^s) where s is the s input and m the length of wordict. Each time we have to compute all possibilities. But using a memoising cache helpe us to compute only one time each node.

time: O(s*m) where s is the length of the string input and m the size of the dictonnary.
space: O(s) we are using an cache of the size of the input s. In addition the cost of recusivity is in wors case the size of s as call in the call stack.


*/


private final static int VALIDE = 1;
private final static int INVALIDE = 0;


public boolean wordBreak(String s, List<String> wordDict) {
	
	boolean[] dp = new boolean[s.length() + 1];

	dp[s.length()] = true;

	for(int i = s.length() - 1; i >= 0; i--) {
		for(String word: wordDict) {
			if(!s.startsWith(word, i)) {
				continue;				
			}
			dp[i] = dp[i + word.length()];
			if(dp[i] == true) {
				break;
			}
		}
	}

	return dp[0];
}


/*
   "neetcode", wordDict = ["neet","code"]

      n  e  e  t  c  o  d  e
                  ^
      0  1  2  3  4  5  6  7

dp =  1 -1 -1 -1  1 -1 -1 -1 


*/

private int dfs(String s, int index, List<String> wordDict, int[] cache) {
	if(index == s.length()) {
		return VALIDE;
	}
	
	if(cache[index] != -1) {
		return cache[index];	
	}

	for(String word: wordDict) {
		
		if(!s.startsWith(word, index)) {
			continue;
		}

		if(this.dfs(s, index + word.length(), wordDict, cache) == VALIDE) {
			cache[index] = VALIDE;
			return cache[index];
		}

	}

	cache[index] = INVALIDE;

	return cache[index];
}

}
