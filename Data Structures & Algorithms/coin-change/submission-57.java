class Solution {
public int coinChange(int[] coins, int amount) {
	if(amount == 0) {
		return 0;
	}

	int max = amount + 1;

	int[] dp = new int[max];

	Arrays.fill(dp, max);

	dp[0] = 0;	

	for(int i = 1; i <= amount; i++) {
		for(int coin: coins) {
			int remaining = i - coin;
			if(remaining >= 0) {
				dp[i] = Math.min(dp[i], 1 + dp[remaining]);
			} 
		}
	}

	if(dp[amount] == max) {
		return -1;
	}

	return dp[amount];
}


}












