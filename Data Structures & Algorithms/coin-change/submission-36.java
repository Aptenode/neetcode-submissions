class Solution {

/*
I'm thinking of using DP, with Top down approach, i'm gonna create the decision tree and use an memoising cache to avoid compute two time the same node

Input: coins = [2,1], amount = 4
                          4
                        /    \
                       2      3
                               \
                                2
                                 \ 
                                  1

time: O(A*C) where A is the amount we try to reach and C the coins array. We are going to run through all coins for each amount.
space: O(A) corresponding to the amount, that we are going to compute and store in the cache. in addition due to recursive progression, we are going to A as nb call in the call stack. It can generate a potential stack over flow.

*/

private final static int INVALIDE_PATH = -1;
private final static int VALIDE_PATH = 0;

public int coinChange(int[] coins, int amount) {
	int max = amount + 1;
	int[] dp = new int[max];

	Arrays.fill(dp, max);

	dp[0] = 0;
	
	for(int i = 1; i <= amount; i++) {
		for(int coin: coins) {
			int current = i - coin;
			if(current >= 0) {
				dp[i] = Math.min(dp[i], dp[current] + 1);
			}
		}
	}
	if(dp[amount] == max) {
		return -1;
	}

	return dp[amount];
}

/*
Input: coins = [5,1,2], amount = 2
                    1
cache=[0  1  1]
       0  1  2
nbCoins=0
*/

private int dfs(int[] coins, int amount, int[] cache) {
	if(amount < 0) {
		return INVALIDE_PATH;
	}

	if(amount == 0) {
		return VALIDE_PATH;
	}

	if(cache[amount] != 0) {
		return cache[amount];
	}
	
	int nbCoins = amount + 1;

	for(int coin: coins) {
		int tmp = this.dfs(coins, amount - coin, cache);

		if(tmp != INVALIDE_PATH) {
			nbCoins = Math.min(nbCoins, tmp);
		}
	}

	if(nbCoins ==  amount + 1) {
		cache[amount] = -1;
	} else {
		cache[amount] = nbCoins + 1;

	}
	return cache[amount];
}
}


















