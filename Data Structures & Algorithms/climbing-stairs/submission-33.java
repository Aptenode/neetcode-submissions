class Solution {


public int climbStairs(int n) {
 	if(n < 4) {
		return n;
	}

	int[] dp = new int[n + 1];

	dp[1] = 1;
	dp[2] = 2;

	for(int i = 3; i <= n; i++) {
		dp[i] = dp[i - 1] + dp[i - 2];
	}

	return dp[n];
}


// public int climbStairs(int n) {
//  	if(n < 4) {
// 		return n;
// 	}
// 	int[] cache = new int[n + 1];

// 	return this.dfs(n, cache);

// }

// private int dfs(int n, int[] cache){
// 	if(n < 0) {
// 		return 0;
// 	} 
// 	if(n == 0) {
// 		return 1;
// 	}

// 	if(cache[n] != 0) {
// 		return cache[n];
// 	}

// 	int left = this.dfs(n - 1, cache);
// 	int right = this.dfs(n - 2, cache);

//     cache[n] = left + right;
// 	return left + right;
// }

}
