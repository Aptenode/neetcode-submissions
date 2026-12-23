class Solution {

/*

I'm thinking of DP, and i'm gonna use first the Top Down approach. With recursivity, i'm gonna run through the strings. We have différents options, if one of the indexes reach the end we stop the path it's invalide, if the chars behind the index, are equal we increase by one each index, if values are different we need we want ot try to increase one of two pointer continue the path, do the same with the other one, and return the max between two path. if the char are equal we can return 1 to validate the path.
We need to use a memoizing cache to avoid to time to compute the same node

time: O(s*2^s) where s is the length of the longest string.
space: O(s) that the length of the longest word as nb of call on the call stack because of the recursivity.

cat
^
crabt
^
012345

[x,x,x]
[x,x,x]
[x,x,x]
[x,x,x]
[x,x,x]

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int longestCommonSubsequence(String text1, String text2) {
	Integer[][] cache = new Integer[text1.length()][text2.length()];

	return this.dfs(text1, 0, text2, 0, cache);
}

/*

c
^
crt
^
012345

[1]
[x]
[x]

*/

private int dfs(String text1, int index1, String text2, int index2, Integer[][] cache) {
	if(index1 == text1.length() || index2 == text2.length()) {
		return INVALIDE;
	}

	if(cache[index1][index2] != null) {
		return cache[index1][index2];
	}

	if(text1.charAt(index1) == text2.charAt(index2)) {
		cache[index1][index2] = VALIDE + this.dfs(text1, index1 + 1, text2, index2 + 1, cache);
	} else {
		int left = this.dfs(text1, index1 + 1, text2, index2, cache);
		int right = this.dfs(text1, index1, text2, index2 + 1, cache);

		cache[index1][index2] = Math.max(left, right);
	}

	return cache[index1][index2];
}


}
