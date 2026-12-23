class Solution {

/*
I'm thinking of using DP, so basically we can use first an TopDown approach meaning we are going to recursively run through the string. Each time we have two options. take one char behind the current index or take two char index & index + 1. if the curernt index == 0 we stop the recursion. else if we can check that the two char are between 10 and 26 two continue the recursition by moving pointer to index + 2. else we can continue recursion by Moving pointer to + 1.
We finish a path when we reach the end so. With these approche the time complexity is going to be O(2^n) where n is the length of the string.
space: O(n) where we are going to have n call in the callstack due to recursivity.


With a memoizing cache we can store the compute node and so only compute each node once so reducing the space complexity to O(n).


	   1111
              ^
           1213
           ^
           

time: O(n)
space: O(n)

*/

public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}

	int[] dp = new int[s.length() + 1];

	dp[0] = 1;
	dp[1] = 1;	

	for(int i = 2; i < s.length() + 1; i++) {
		int num = Integer.parseInt(s.substring(i - 2, i));

		int current = 0;
		if(num >= 10 && num <= 26) {
			current = dp[i - 2]; 	
		}

		if(s.charAt(i - 1) != '0') {
			current += dp[i - 1];
		}
		dp[i] = current;
	}

	return dp[s.length()];
}

/*

           1  2  1  3
           1     2  
           0  1  2  3

       dp  5  3  2  1

*/

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return 1;
	}
	
	if(cache[index] != -1) {
		return cache[index];		
	}


	if(s.charAt(index) == '0') {
		return 0;
	}

	if(index + 1 < s.length()) {
		int num = Integer.parseInt(s.substring(index, index + 2));

		if(num >= 10 && num <= 26) {
			cache[index] = this.dfs(s, index + 2, cache);
		}
		
	}

	cache[index] += this.dfs(s, index + 1, cache);

	return cache[index];
}

}













