class Solution {

/*

I'm thinking of using DP, with first top down approach.

I'm gonna recursively running through my string with a pointer, index. And each time i'm gonna check if from this index, my string statswith each word of my dico, and so i'm gonna recursively continue each path. if my index reach the end of the s input, it's a succes, if it gove over, it's an invalid path etc. and so i'm going to run through each char of my word, and for each subword, run through all dico to continue. time: O(s * d^s ) where s is the length of the string and d the dico
With a memoizing cache we can store the computed node, and so reducing the time complexity to O(s * m ) where s is the length of the string and m the size of the dico.

time: O(s * m *s) where s is the length of the string and m the size of the dico. For each lap we have to run again the string to compare it with the word of the dico
space: O(s) we are with the recursivity in worst case the length of the input string, as call in the call stack.

*/

private final static int VALIDE = 1;
private final static int INVALIDE = -1;

public boolean wordBreak(String s, List<String> wordDict) {

	boolean[] dp = new boolean[s.length() + 1];

	dp[s.length()] = true;

	for(int i = s.length() - 1; i >= 0; i--) {
		for(String word: wordDict) {
			if(!s.startsWith(word, i)) {
				continue;
			}

			if(dp[i] == true) {
				break;
			}

			dp[i] = dp[i + word.length()];
		}
	} 

	return dp[0];
}


/*

 "applepenapple", wordDict = ["apple","pen","api"]

         a  p  p  l  e  a  p  e
         1              2        3
         0  1  2  3  4  5  6  7  8  9 10 11 12
        
         1  0  0  0  0  1  0  0  1  0  0  0  0 
	

*/


private int dfs(String s, int index,  List<String> wordDict, int[] cache) {
	if(index > s.length()) {
		return INVALIDE;
	}
	if(index == s.length()) {
		return VALIDE;
	}
	if(cache[index] != 0) {
		return cache[index];
	}

	for(String word: wordDict) {
		if(!s.startsWith(word, index)) {
			continue;	
		}
		if(dfs(s, index + word.length(), wordDict, cache) == VALIDE) {
			cache[index] = VALIDE;
			return cache[index];
		}
	}

	cache[index] = INVALIDE;
	return cache[index];
}


}
