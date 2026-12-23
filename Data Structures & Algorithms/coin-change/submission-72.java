class Solution {

/*
time: O(n^t/min(n))
space: O(n)


5,2,1  t= 3
    1

curr=3

*/

private final int VALIDE = 0;
private final int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	Integer[] cache = new Integer[amount + 1];

	return this.dfs(coins, amount, amount , cache);
}

/*

5,2,1  t= 3
    1

curr=0
cache=. 1 1 2
      0 1 2 3
*/

private int dfs(int[] coins, int amount, int sum, Integer[] cache) {
	if(sum == 0) {
		return VALIDE;
	}

	if(cache[sum] != null) {
		return cache[sum];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin: coins) {
		int current = sum - coin;
		if(current < 0) {
			continue;
		}
		
		int tmp = this.dfs(coins, amount, current, cache);
		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, tmp + 1);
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
