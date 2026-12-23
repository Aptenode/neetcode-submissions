class Solution {

/*
We have different approach the Top Down, so without memoizing cache, we are going to compute two time the same node and get a exponential complexity.

                                        t=4
                                        4
                                       /   \
                                      -1     -2
                                    / \       /\
                                  -1    -2   -1 -2
                                 /\      /   /
                               -1 -2    -1  -1
                               /
                              -1
*/

public int climbStairs(int n) {
	int[] cache = new int[n+1];

	Arrays.fill(cache, -1);

	return this.dfs(n, cache);

}


private int dfs(int n, int[] cache) {
	if(n < 0) {
		return 0;
	}

	if(n == 0) {
		return 1;
	}

	if(cache[n] != -1) {
		return cache[n];
	}

	int left = this.dfs(n - 1, cache);

	int right = this.dfs(n - 2, cache);

	cache[n] = left + right;

	return cache[n];
}


}