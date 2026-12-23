class Solution {




/*
I'm thinking of creating a decision tree, so with DP and dfs. i'm going to use tan Top down approach, and so i'm gonna start from the targeted amount and each time try to substract each coin, and so recursively do it again and again until we reach 0 or < 0. I just need to get the minimum value to the node parent, and return + 1 each time, if it's going to be < 0 i'm gonna return -1 and so skip the path. Without a memoising cache we have in terme of time complexity 0(n^t/s) where n is the length of the input, so the coins, t the targeted amount and s the smallest coin. But with a cache we are going to store the result of each amount avoid to compute two time the same amount. We are running recursively with postorder way

time: O(n*s) where n is the number of coin and s the targeted amount, we are going to run through all amount as possible and for each coins n each time.
space: O(t/s) where t is the targeted amount and s the smallest coin, and so we are going to have this has call in the callstack. In addition we use only primitive variable that is fixe and cost O(1).

*/


public int coinChange(int[] coins, int amount) {
	
	int max = amount + 1;
	int[] dp = new int[max];
	
	Arrays.fill(dp, max);

	dp[0] = 0;

	for(int i = 1; i <= amount; i++) {
		for(int coin: coins) {
			int current = i - coin;
			if(current >= 0) {
				dp[i] = Math.min(dp[i], 1 + dp[current]);
			}	
		}

	}

	if(dp[amount] == max) {
		return -1;	
	}
	return dp[amount];
}

/*
[5,1], amount = 2
 ^
cache=[0,1]
       0 1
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

	for(int coin: coins) {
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













