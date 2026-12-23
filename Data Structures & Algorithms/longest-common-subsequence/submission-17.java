class Solution {

/*

I'm thinking of DP, with first a top down approach. With dfs and two pointers, we are run through each strings. If we reach the end of any of them, we return 0. And so if the two chars are equal we continue to explore the path and returing the result of the recursive call + 1 for the valide path. if there are not, we have to explore the two path recursively and return the best.
With a memoizing we are able to compute only once each node. reducin the complexity from O(2m+n) to O(m * n)

O(m * n): where m and n are the length of the inputs. We are going from on string's char, to try all the other chars of the other string.

O(n): where n is the longest string of the input, the length of it correspond to the nb of call in the callstack due to recursivity.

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


/*

cat

cad



*/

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
