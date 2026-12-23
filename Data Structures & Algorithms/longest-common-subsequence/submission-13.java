class Solution {

/*


I'm thinking to DP with Top Down approach first. We are using dfs to run through strings with two index. We have two options, first if chars of both strings are equal, in this case we increase by one eache index. Other case, chars are different, so we have to explore two path, one increase index1 by one the other increasing index2 by one. I can use memoizing cache to avoid compute two time the same node.So with cache we reduce complexity from O(2^n+m) where n and m are the length of strings, to O(n*m)


cat
  ^
cbt
  ^


time: O(n * m) we are for each char of one string compare it in worst case with the whole other string.
space: O(n * m) we are going to store computes in 2D cache of the width and heigh of the input. In addition due to recursivity we are going to the length of the longest word as call in the call stack corresponding of the height of the tree.



*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int longestCommonSubsequence(String text1, String text2) {
	
	int[][] dp = new int[text1.length() + 1][text2.length() + 1];

	for(int i = text1.length() - 1; i >= 0; i--) {
		for(int j = text2.length() - 1; j >= 0; j--) {
			int c1 = text1.charAt(i);
			int c2 = text2.charAt(j);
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

      c  a  t
      1 
      c  b  t
      1 

      0  1  2

dp    
*/

private int dfs(String text1, int index1, String text2, int index2, Integer[][] dp) {
	if(index1 == text1.length() || index2 == text2.length()) {
		return INVALIDE;
	}

	if(dp[index1][index2] != null) {
		return dp[index1][index2];
	}

	char c1 = text1.charAt(index1);
	char c2 = text2.charAt(index2);

	if(c1 == c2) {
		dp[index1][index2] = VALIDE + this.dfs(text1, index1 + 1, text2, index2 + 1, dp);
	} else {
		int left =  this.dfs(text1, index1 + 1, text2, index2, dp);
		int right =  this.dfs(text1, index1, text2, index2 + 1, dp);

		dp[index1][index2] = Math.max(left, right);
	}

	return dp[index1][index2];
}





}

























