class Solution {


public int climbStairs(int n) {
	int[] cache = new int[n + 1];

    return this.dfs(n, cache);
}

/*
n=3
                   3
                  /  \
                 -1  -2
                 /\   /\
               -1 -2 -1 -2

*/

private int dfs(int n, int[] cache) {
    if(n < 0) {
        return 0;
    }
    if(n == 0) {
        return 1;
    }
    if(cache[n] != 0) {
        return cache[n];
    }
    

    int left = this.dfs(n - 1, cache);
    int right = this.dfs(n - 2, cache);
    
    cache[n] = left + right;
    
    
    return left + right;
}
}
