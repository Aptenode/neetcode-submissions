class Solution {

/*

I'm thinking of DP and so the top down approach.

I'm gonna use recursivity to create the decision tree.
                           
            [5,1,2], amount = 4
                            4 
                         /      \
                        3        2
                     /  \        / \
                    2    1      1   0
                   / \    \    /
                  1   0    0  0
                 /
                0

And so using a cache help use to compute node once each time so reducing time complexity from O(n^a/s) where n is the number of coin a the amount and s the smallest coin, to O(a * n) where for each amount we are going to run through all the coins once.

time O(a * n)
space: O(n) where n corresponding of the heigh of the tree, and so O(a / s) a mount divide by the smallest coin of the input, in worst case if s = 1 we can resume it to O(a) => O(n).
 

*/



private final static int VALIDE = 0;
private final static int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	int max = amount + 1;
	int[] dp = new int[max];

	Arrays.fill(dp, max);
      
        dp[0] = 0;

	for(int i = 1; i <= amount; i++) {
		for(int coin : coins) {
			int currentAmount = i - coin;
			if(currentAmount >= 0) {
				dp[i] = Math.min(dp[i], dp[currentAmount] + 1);
			}	
 
		}
	
	}
	
	if(dp[amount] == max) {
		return -1;
	}

	return dp[amount];
}

/*
            [5,2,1], amount = 3
                 ^
                    3
                  /   \
		 1     2
                /     / \ 
               0     1   0
                    / 
                   0
	cache = 0  1  1  0 
                0  1  2  3
*/

private int dfs(int[] coins, int amount, int[] cache) {
	if(amount < 0) {
		return INVALIDE;
	}
	if(amount == 0) {
		return VALIDE;
	}

	if(cache[amount] != 0) {
		return cache[amount];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int tmp = this.dfs(coins, amount - coin, cache);
		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, tmp);	
		}
	}

	if(nbCoins == Integer.MAX_VALUE) {
		cache[amount] = INVALIDE;
	} else {
		cache[amount] = nbCoins + 1;
	}
	
	return cache[amount];
}
}
