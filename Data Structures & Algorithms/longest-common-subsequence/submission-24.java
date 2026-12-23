class Solution {


/*
I'm thinking of DP 2D. And first the top down approach. We have each to run through both string with pointers, and compare the values behind thoses pointers. If it's equal we can continue exploring the strings by Moving the two indexes to indexes + 1.
If there are not equal we have to div on the path where we move only one the two pointers and vice versa. So at the end we have to return the max value between the two path. If the both are equal i have to return the last value + 1.
So in terme of complexity it's going to be time : (2^n+m) because each time we have two choices move both pointers to +1 or only one on two. in terme space it would have been O(n+m) du to the length of the twos tring as call in the call stack.

But we can do better with cache we can avoid compute two time the same node:


cat
  ^
cbt
  ^

that is going to reduce the time complexity to O(m*n)
for the space we are going to have and 2D cache of the size of the input so O(m*n)


*/


private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int longestCommonSubsequence(String text1, String text2) {
	int[][] dp = new int[text1.length() + 1][text2.length() + 1];


	for(int i = text1.length() - 1; i >=0; i--) {
		for(int j = text2.length() - 1; j >= 0; j--) {
			char c1 = text1.charAt(i);
			char c2 = text2.charAt(j);
			
			if(c1 == c2) {
				dp[i][j] = VALIDE + dp[i + 1][j + 1];
			} else {
				dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
			}
		}
	}
	
	return dp[0][0];
}


/*
cbt
  ^
cat
  ^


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






















