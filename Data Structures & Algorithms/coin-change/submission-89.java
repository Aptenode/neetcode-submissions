class Solution {

/*     
    time: O(n^t/min(n))
    space: O(t/min(n))


5,2,1  t = 3
    ^


    time: O(t/min(n))
    space: O(t/min(n))

with memoizing cache i can reduce the complexity


*/

private final int VALIDE = 0;
private final int INVALIDE = -1;


public int coinChange(int[] coins, int amount) {
	Integer[] dp = new Integer[amount + 1];

	return dfs(coins, amount, dp);
}

/*

5,2,1  t = 1
    ^
amount

dp=[. 1 1 2]
    0 1 2 3

nbCoins=2232343
*/

private int dfs(int[] coins, int amount, Integer[] dp) {
	if(amount == 0) {
		return VALIDE;
	}

	if(dp[amount] != null) {
		return dp[amount];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int current = amount - coin;
		if(current < 0) {
			continue;
		}

		int tmp = dfs(coins, current, dp);

		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, tmp + 1);
		}
	}
	
	if(nbCoins == Integer.MAX_VALUE) {
		dp[amount] = INVALIDE;
	} else {
		dp[amount] = nbCoins;
	}
	
	return dp[amount];
}
}
