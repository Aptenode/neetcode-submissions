class Solution {

/*

I'm thinking of DP and first using Top down approach, du to non contigus resul to provide, i'm gonna create the decision tree. With a memoising cache i'm gonna store the computed node. With recursivity with dfs, and an index we are Moving to the s string with the length of each word of the dico. I we reach the end of the s we know we got a valid path and we can stop the process
and return true. to recusirvely dive in the path we have to compare the new chunck from s and the current word from the dico

time: O(s * m * s) where s is the nb of char of the string in input. So in worst case we are going to run through all dico's word m for the whole s input. In addition we are going to compare the each current word of the dico with the string behind index that can be in worst case s.

space: O(s) we are going in worst case to have the length of the input string as nb call in the call stack.

*/

private static final int VALIDE = 1;
private static final int INVALIDE = 0;

public boolean wordBreak(String s, List<String> wordDict) {
	int[] cache = new int[s.length()];

	Arrays.fill(cache, -1);	

	int result = this.dfs(s, 0, wordDict, cache);	
		
    return result == VALIDE;
}

/*
"applepenapple", wordDict = ["apple","pen","ape"]
        a  p  p  l  e  p  e  n  a  p  p  l  e
        1              2        3             4
        0  1  2  3  4  5  6  7  8  9 10 11 12

dp      1 -1 -1 -1 -1  1 -1 -1  1 -1 -1 -1 -1 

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

















