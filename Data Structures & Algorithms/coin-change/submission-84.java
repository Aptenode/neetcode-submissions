class Solution {

/*     
    time: O(n*m)
    space: O(m)

  5,2,1    amount=3
      ^
 1

 3 2 1
 2 1 1
 0 1 2
 
 


*/


private final int VALIDE = 0;
private final int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	Integer[] cache = new Integer[amount + 1];

	return this.dfs(coins, amount, cache);
	
}

/*

  5,2,1    amount=3
      ^
 1

 0 1 2 3
   1 1 2
 0 1 2 3

nb=234243
 
*/

private int dfs(int[] coins, int amount, Integer[] cache) {
	if(amount <= 0) {
		return VALIDE;
	}
	
	if(cache[amount] != null) {
		return cache[amount];
	}

	int nbCoins = Integer.MAX_VALUE;

	for(int coin : coins) {
		int leftOver = amount - coin;
		if(leftOver < 0) {
			continue;
		}
		int tmp = this.dfs(coins, leftOver, cache);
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
