class Solution {

/*
It's DP, i'm thinking first of using Top Down approach. So with recursivity, i'm going with an index, run through the input string and each time try to compare the chunk of the string to all the dic, if there matches we are going to continue recursively the path. We can use an memoising cache to store the compute node, avoiding compute to time the same node.

time: O(s * m * s) where s is the length of the string and m the nb element of the dico, so we are going in worst for each char of the string run through all the dico's elements. Each time we are going to compare the current dico element and the chunck of s, in worst case it can be the whole string instead of a chunck.

space: O(s) where in worst case we are going to have s as nb of call in the callstack because of the recursivity, and in addition we are going to have to store s computed node in worst case in the cache.

    a  p  p  l  e  p  e  n  a  p  p  l  e ["apple","pen","ape"]
                            ^
    0  1  2  3  4  5  6  8  9 10 11 12 13

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public boolean wordBreak(String s, List<String> wordDict) {
	boolean[] dp = new boolean[s.length() + 1];

	dp[s.length()] = true;


	for(int i = s.length() - 1; i >= 0; i--) {
		for(String word: wordDict) {
			if(s.startsWith(word, i)) {
				if(dp[i] == true) {
					break;
				}

				dp[i] = dp[i + word.length()];
			}
		}
	}	

	return dp[0];
}

/*
     a  p  p  l  e  p  e  n  a  p  i ["apple","pen","ape"]
                           
     0  1  2  3  4  5  6  7  8  9 10 11 12 13
ca= -1 -1 -1 -1 -1 -1 -1 -1 -1 -1 -1 -1 -1 

*/

private int dfs(String s, int index, List<String> wordDict, int[] cache) {
	if(index > s.length()) {
		return INVALIDE;
	}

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
			return VALIDE;
		}

	}

	cache[index] = INVALIDE;

	return cache[index];
	
}

}




















