class Solution {

/*

time: O(t*n)
space: O(t/min(n))

5,4,4    amount=3
  ^




*/

private final int VALIDE = 0;
private final int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	int[] cache = new int[amount + 1];
	
	return this.dfs(coins, amount, 0, cache);
}

/*

5,2,1    amount=3
    

.  3  2  1
0  1  2  3

sum=0

*/

private int dfs(int[] coins, int amount, int sum, int[] cache) {
	if(sum == amount) {
		return VALIDE;
	}

	if(cache[sum] != 0) {
		return cache[sum];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int current = sum + coin;
		if(current < 0 || current > amount) {
			continue;
		}
		
		int tmp = this.dfs(coins, amount, current, cache);
		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, 1 + tmp);
		}
	}
	
	if(nbCoins == Integer.MAX_VALUE) {
		cache[sum] = INVALIDE;
	} else {
		cache[sum] = nbCoins;
	}
	return cache[sum];
	
}
}
