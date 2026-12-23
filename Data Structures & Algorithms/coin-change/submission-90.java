class Solution {
/*     
    time: O(n*t)
    space: O(t)
*/
public int coinChange(int[] coins, int amount) {
	Integer[] dp = new Integer[amount + 1];
	
	return dfs(coins, amount, dp);
}

/*
    5,1,2  t=3
      ^
min=1

dp=[. 1 1 2]
    0 1 2 3
*/
private int dfs(int[] coins, int targetRemaining, Integer[] dp) {
	if(targetRemaining == 0) {
		return 0;
	}
	if(targetRemaining < 0) {
		return -1;
	}
	if(dp[targetRemaining] != null) {
		return dp[targetRemaining];
	}

	int minCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int current = targetRemaining - coin;
		if(current < 0) {
			continue;
		}

		int explore = dfs(coins, current, dp);
		if(explore != -1) {
			minCoins = Math.min(minCoins, explore + 1);
		}
	}

	if(minCoins == Integer.MAX_VALUE) {
		dp[targetRemaining] = -1;
	} else {
		dp[targetRemaining] = minCoins;
	}

	return dp[targetRemaining];
}

}
