class Solution {

/*     
    time: O(n+m)
    space: O(n+m)

  c  a  t
    ^
  c  r  a  b  t
     ^ 
 
 a
 ^
 b  a  
 ^

*/

public int longestCommonSubsequence(String text1, String text2) {
	Integer[][] dp = new Integer[text1.length()][text2.length()];
	return dfs(text1, 0, text2, 0, dp);
}


private int dfs(String text1, int index1, String text2, int index2, Integer[][] dp) {
	if(index1 == text1.length() || index2 == text2.length()) {
		return 0;
	}
	if(dp[index1][index2] != null) {
		return dp[index1][index2];
	}

	int result = 0;

	if(text1.charAt(index1) == text2.charAt(index2)) {
		result = 1 + dfs(text1, index1 + 1, text2, index2 + 1, dp);
	} else {
		int first = dfs(text1, index1 + 1, text2, index2, dp);
		int second = dfs(text1, index1, text2, index2 + 1, dp);

		result = Math.max(first, second);
	}

	dp[index1][index2] = result;

	return dp[index1][index2];
}
}
