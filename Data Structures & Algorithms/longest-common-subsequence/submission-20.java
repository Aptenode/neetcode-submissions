class Solution {


/*

I'm thinking of DP, and use first the Top Down approache. So with two pointer i'm gonna move to both string, and compare both current char. If they are equal i increase both pointer and continue discover the left over until we reach the end of each other word. This is so a valide node. If chars aren't equals I must try to increase one of both pointers and continue exploring path, do the same we the other and take the max between the two path so it's an invalide node. And so with recursivity we are able to get the length of the longest subsequence. In terme of complexity O(2^m+n) where m is the length of the first string and n the length of the second and so in worst case we have to explore each combinsation. We can reduce the complexity with a memoizing cache. Each time we compute a node we can save the compute in a cache in 2D and so get and O(m * n).

cat
 ^
cpt
  ^
res=2

time :  O(m * n);

space: O(m * n) we are going to have the length of both string as call in the call stack, aside we are going to store all the compute node in a 2D array of the size of the input.


*/


private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int longestCommonSubsequence(String text1, String text2) {
	int[][] dp = new int[text1.length() + 1][text2.length() + 1];

	for(int i = text1.length() - 1; i >= 0; i--) {
		for(int j = text2.length() - 1; j >= 0; j--) {
			char c1 = text1.charAt(i);
			char c2 = text2.charAt(j);

			if(c1 == c2) {
				dp[i][j] = 1 + dp[i + 1][j + 1];
			} else {
				dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
			}
		}
	}

	return dp[0][0];
}

private int dfs(String text1, int index1, String text2, int index2, Integer[][] cache) {
	if(index1 == text1.length() || index2 == text2.length()) {
		return INVALIDE;
	}

	if(cache[index1][index2] != null) {
		return cache[index1][index2];
	}

	char c1 = text1.charAt(index1);
	char c2 = text2.charAt(index2);
	if(c1 == c2) {
		cache[index1][index2] = VALIDE + this.dfs(text1, index1 + 1, text2, index2 + 1, cache);
	} else {
		int left = this.dfs(text1, index1 + 1, text2, index2, cache);
		int right = this.dfs(text1, index1, text2, index2 + 1, cache);
		cache[index1][index2] = Math.max(left, right);
	}

	return cache[index1][index2];
}

}












