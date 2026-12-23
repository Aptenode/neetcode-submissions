class Solution {


/*
I'm thinking of doing it with DP, and first Top down approach. I'm thinking of creating the decision tree recursively based on amount, and so i'm gonna start from the top and valid a path if I reach 0 invalide it otherwise. We have for each amount to try each coins to substract to the current amount until we reach 0 or < 0. We are going to use a memoizing cache to compute only one time each amount meat. So reducing O(c^t/s) where c is the nb of coins, t the amount targetted et s the smallest coin.


time: O(C*A) where C is the number of coins and A the amount targeted, we are going to run from the amount through all the coins each time, and do it again and gain until we reach 0.

space: O(A/S) where A si the amount and S the smallest coin representing the nb of call in the call stack.

*/

private final static int VALID_PATH = 0;
private final static int INVALID_PATH = -1;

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
[5,1], amount = 4
   ^
cache= 0 0 0 0 0
       0 1 2 3 4
nbCoins=100+
*/

private int dfs(int[] coins, int amount, int[] cache) {
	if(amount < 0) {
		return INVALID_PATH;
	}

	if(amount == 0) {
		return VALID_PATH;
	}
	
	if(cache[amount] != 0) {
		return cache[amount];
	}

	int nbCoins = amount + 1;

	for(int coin : coins) {
		int tmp = this.dfs(coins, amount - coin, cache);

		if(tmp != INVALID_PATH) {
			nbCoins = Math.min(nbCoins, tmp);
		}
	}


	if(nbCoins == amount + 1) {
		cache[amount] = INVALID_PATH;
	} else {
		cache[amount] = nbCoins + 1;
	}

	return cache[amount];
}
}























