class Solution {
public int coinChange(int[] coins, int amount) {
	int max = amount + 1;

	int[] dp = new int[max];
	
	Arrays.fill(dp, max);

	dp[0] = 0;

	for(int i = 1; i <= amount; i++) {
		for(int coin: coins) {
			int previous = i - coin;

			if(previous >= 0) {
				dp[i] = Math.min(dp[i], 1 + dp[previous]);
			}
		}	
	}


	if(dp[amount] == max) {
		return -1;
	}

	return dp[amount];
}
}












