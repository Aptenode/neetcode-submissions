class Solution {


/*

I'm thinking of the DP, Top Down approach, by begin from the top i have to reach 0 by substractif 1 or 2

                         3            
                      /    \
                     -1     -2
                     / \      \
                    -1 -1     -1
                   /
                  -1
By recursivity, we are going to create the decision tree, with a memoizing cache we can store each computing of each node.

And so reducing time complexity to O(2^n) by O(n)

time: O(n), where n is the number of stairs.

space: O(n)n we are going to store all nodes, corresponding to the nb of stairs

*/

public int climbStairs(int n) {
    if(n == 1) {
        return 1;
    }
    
	int nMinus2 = 1;
	int nMinus1 = 2;
	int current = nMinus1;

	for(int i = 3; i <= n; i++) {
		current = nMinus2 + nMinus1;

		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;
}

/*
                         3            
                      /    \
                     -1     -2
                     / \      \
                    -1 -2     -1
                   /
                  -1
 3

cache=[0  1  0  0]
       0  1  2  3

*/

private int dfs(int node, int[] cache) {
	if(node < 0) {
		return 0;	
	}

	if(node == 0) {
		return 1;
	}

	if(cache[node] != -1) {
		return cache[node];
	}

	int twoStairs = this.dfs(node - 2, cache);
	int oneStair = this.dfs(node - 1, cache);

	cache[node] = twoStairs + oneStair;

	return cache[node];
}


}
