class Solution {

/*

I'm thinking of the first approach that is Top Down with memozing cache two avoir two have Something exponential and to stack overflow.
So i'm going to use a cache to store the node previously compute.

                              4
                           /     \
                          -1     -2
                       /    \    /   \
                     -1     -2   -1    -2
                   /\       /    /
                -1  -2    -1   -1        
                /
              -1  
*/


public int climbStairs(int n) {
	if(n < 4) {
		return n;
	}

	int[] cache = new int[n + 1];

	cache[1] = 1;
	cache[2] = 2;

	for(int i = 3; i <= n; i++) {
		cache[i] = cache[i - 1] + cache[i - 2];
	}

	return cache[n];
	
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
	
	int res = left + right;

	cache[n] = res;

	return res;

}
}
