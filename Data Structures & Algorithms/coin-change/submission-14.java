class Solution {

/*
I'm thinking of dynamic programming instead of greedy aproach, With a Top down approach, i'm gonna create a decision Tree, based for each node on the computed amount, with a mémoizing cache we will be able to reduce complexity from O(n^t/s) where n is the length of the input, t the target amount and s the smallest coin from the input, but with memoising cache we are able to reduce the time complexity to O(n). So for each i'm gonna run through all coins recursively until we reach an negative amount and so return -1.

time: O(n) where n is the length of the input.
space: O(t/s) we are recursively, going to have in worst case the target amount divide by the smallest coint of the input has nb of call in the call stack. 

*/

public int coinChange(int[] coins, int amount) {
	int[] cache = new int[amount + 1];
	return this.dfs(coins, amount, cache);
}

/*

Input: coins = [1,3,10], amount = 4

                     /   |   \
                    3    1    -6
0 1 0 0 0 
0 1 2 3 4

*/

private int dfs(int[] coins, int amount, int[] cache) {
	if(amount < 0) {
		return -1;
	}

	if(amount == 0) {
		return 0;
	}

	if(cache[amount] != 0) {
		return cache[amount];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin : coins) {
		int tmp = this.dfs(coins, amount - coin, cache);
		if(tmp != -1) {
			nbCoins = Math.min(nbCoins, tmp);
		}
	}

	

	if(nbCoins == Integer.MAX_VALUE) {
        cache[amount] = -1;
	} else {
        cache[amount] = nbCoins + 1;
	}

    return cache[amount];
}

}






