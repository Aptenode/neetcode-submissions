class Solution {
/*     
    time: O(n*t)
    space: O(t)

 7 4 1  t= 5
     ^
 0 1 2 3 1 2 
 0 1 2 3 4 5


 
*/

public int coinChange(int[] coins, int amount) {
	Integer[] dp = new Integer[amount + 1];

	return this.dfs(coins, amount, dp);
}

/*
 7 1 4  t= 5
     ^
 . 1 2 3 4 5 
 0 1 2 3 4 5

min=24343434

*/

private int dfs(int[] coins, int amount, Integer[] dp) {
	if(amount == 0) {
		return 0;
	}

    if(amount < 0) {
        return -1;
    }

	if(dp[amount] != null) {
		return dp[amount];
	}

	int minCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int current = amount - coin;
		if(current < 0) {
			continue;
		}
		int tmp = this.dfs(coins, current, dp);
        if(tmp != -1) {
            minCoins = Math.min(minCoins, tmp + 1);
        }
		
	}

	if(minCoins == Integer.MAX_VALUE) {
		dp[amount] = -1;	
	} else {

		dp[amount] = minCoins;
	}

	return dp[amount];
}
}
