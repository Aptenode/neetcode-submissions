class Solution {

/*

time: O(t*n)
space: O(t) t corresponding to the amount due to memoizing cache


5,2,1  t=3
    ^ 
0 1 2 3
0 1 1 2


*/

private final int VALIDE = 0;
private final int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	if(amount == 0) {
		return VALIDE;
	}

	Integer[] cache = new Integer[amount + 1];

	return this.dfs(coins, amount, cache);	
}

/*
5,2,1  t=3
    ^ 
0 1 2 3
. 1 1 2
*/

private int dfs(int[] coins, int amount, Integer[] cache) {
	if(amount == 0) {
		return VALIDE;
	}

	if(cache[amount] != null) {
		return cache[amount];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin : coins) {
		int current = amount - coin;
		if(current < 0) {
			continue;
		}

		int tmp = this.dfs(coins, current, cache);
		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, tmp + 1);
		}
		
	}

	if(nbCoins == Integer.MAX_VALUE) {
		cache[amount] = INVALIDE;
	} else {
		cache[amount] = nbCoins;
	}
	return cache[amount];
}

}
