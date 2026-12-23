class Solution {


/*

First approach is DP with Top down and so recursivity. We are going to run through both string input, with their own indexes. Each time we are going to compare so if chars behind indexes are equal if it's we continue the path by increase both indexes to + 1. The result of this node is the return of the current path + 1. Otherwise if it's not equal, we have to explore the path where we move only one index, so let's say the left and the right path. We are going to return the max result of the both path. We stop a path when any of them is out of scop and textX.length() == indexX. We can compute to time the same node, so to avoid that we can use an memoizing cache to store the result of each of them (combination of the two pointers). So that is going to help us reducing the time complexity to O(2^(m+n))

time: O(m+n) Where m is the lenght of the first text and n the length of the second. With the memoizing cache we are going to compute each node once.

space: O(m+n) we are going to have a memoizing cache of the same size than the input. AlongSide we are going to have m + n call as call in the call stack.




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
				dp[i][j] = Math.max(dp[i][j + 1], dp[i + 1][j]); 
			}
		}
	}

	return dp[0][0];
}



/*

cart
^
cabt
^
 0   1   2   3
 c   a   r   t
[3] [ ] [ ] [ ] c 0

[ ] [2] [ ] [ ]  a 1
	
[ ] [ ] [ ] [0]  b 2

[ ] [ ] [ ] [1]  t 3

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
		cache[index1][index2] = this.dfs(text1, index1 + 1, text2, index2 + 1, cache) + VALIDE;
	} else {
		int left = this.dfs(text1, index1 + 1, text2, index2, cache);
		int right = this.dfs(text1, index1, text2, index2 + 1, cache);

		cache[index1][index2] = Math.max(left, right);
	}

	return cache[index1][index2];
}

}























