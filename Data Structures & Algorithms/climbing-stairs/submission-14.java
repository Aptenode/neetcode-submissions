class Solution {


public int climbStairs(int n) {
	int[] cache = new int[n + 1];
	return this.dfs(n, 0, cache);
}

private int dfs(int n, int sum, int[] cache) {
	if(sum > n) {
		return 0;
	}

	if(sum == n) {
		return 1;
	}

	if (cache[sum] != 0) {
		return cache[sum];
	}


	int left = this.dfs(n, sum + 1, cache);
	int right = this.dfs(n, sum + 2, cache);


	cache[sum] = left + right;

	return left + right;
}


}
