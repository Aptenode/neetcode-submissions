class Solution {

/*

I'm thinking of DP with top down approach so recursive approach.
I'm thinking of start from the amount, and each time try each coin until we reach 0. If we reach 0 it's a valide path, else if we go under zero it's an unvalid one.

By doing that we are going to have the following complexity:

time: O(n^a/s) where n the number of coins. and a is the targeted amount and s the smallest coin. Each time we have to run through the list of coins and so doing it in worst case the target amount divide by the smallest coin.
space: O(a/s) we are going to have in terme of recursive call and so call in the callstack, in worst case, the target amount divide by the smallest coin nb of call.

We can do better with a memoizing cache and so compute only one time each node. Reducing the time complexity to a/s.

1,5,10 a=12

       0  0  0  0  0  0  0  0  3   2   1   0 
cache= 1  2  3  4  5  6  7  8  9  10  11  12


*/


private final static int INVALIDE = -1;
private final static int VALIDE = 0;

public int coinChange(int[] coins, int amount) {
 	int[] cache = new int[amount + 1];

	return this.dfs(coins, amount, cache);
}

/*
5,2,1 a=3
    ^

       0  1  1  2 
cache= 0  1  2  3

nbCoins=0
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

	for(int coin : coins) {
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












