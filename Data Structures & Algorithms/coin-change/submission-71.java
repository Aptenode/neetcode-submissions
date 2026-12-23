class Solution {

/*
time: O(n*t/min(n))
space: O(t)

5,2,1  t=3
  ^
sum=0

cache=....
      0123

*/

private final int VALIDE = 0;
private final int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	
	Integer[] cache = new Integer[amount + 1];

	return this.dfs(coins, amount, 0, cache);	

}

/*
2  t=3
    1
sum=0

cache=...1
      0123

nb=1

*/


private int dfs(int[] coins, int amount, int sum, Integer[] cache) {
    if(sum < 0) {
        return INVALIDE;
    }
	if(sum == amount) {
		return VALIDE;
	}

	if(cache[sum] != null) {
		return cache[sum];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin : coins) {
		if(coin + sum > amount) {
			continue;
		}
		int current = this.dfs(coins, amount, coin + sum, cache);
		if(current != INVALIDE) {
			nbCoins = Math.min(nbCoins, current + 1);
		}
	}

	
	if(nbCoins ==  Integer.MAX_VALUE) {
		cache[sum] = INVALIDE;
	} else {
		cache[sum] = nbCoins;
	}

	return cache[sum];
}
}
