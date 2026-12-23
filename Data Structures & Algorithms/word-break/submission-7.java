class Solution {

/*

I'm thinking of using DP, i'm gonna use Top Down approach, and create a decision tree. i'm gonna recursively running through the s string with and index. Each time i substring the current word that we are running on from the wordDict, and if match there is we dive in the path. we are going to return true if index == s.length. We are going to use a cache to avoid compute to time the same node.

time: O(s * m ) we are going to run through all the string for each word of the dicto again and gain m is the length of the wordict input and s the length of the s input.
space: O(s / m) we are going to construct a tree with the height corresponding in worst case to the s input length divide by the smallest word in the dictonary.


"c a r s i n c o u c o u" car cars in sin coucou
         ^   ^ 
       ^     ^
*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public boolean wordBreak(String s, List<String> wordDict) {
	int[] cache = new int[s.length()];
	Arrays.fill(cache, -1);

	int result = this.dfs(s, 0, wordDict, cache);	

	return result == VALIDE; 	
}

/*
"applepenapple", wordDict = ["apple","pen","ape"]


    a  p  p  l  e  p  e  n  a  p  p  l  e
    1              2        3
    0  1  2  3  4  5  6  7  8  9 10 11 12
dp=-1 -1 -1 -1 -1  1 -1 -1  1 -1 -1 -1 -1

*/

private int  dfs(String s, int index, List<String> wordDict, int[] cache) {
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
		int lastCharLoc = index + word.length();
		if(lastCharLoc > s.length()) {
			continue;
		}
		if(word.equals(s.substring(index, lastCharLoc))) {
			if (this.dfs(s, lastCharLoc, wordDict, cache) == VALIDE) {
				cache[index] = VALIDE;
				return cache[index];
			}
		}
	}
			
	cache[index] = INVALIDE;

	return cache[index];
}




}