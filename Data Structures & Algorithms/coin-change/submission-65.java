class Solution {

/*

I'm thinking of using an recursive approach and so DP Top Down.
I'm gonna first start at the amount and try to reach 0 by substracting the current amount with each coins. If we have an negative current amount we invalide the path.


time: O(n^(t/min(n))) where n is the number of coin. and t the amount that we are looking for. We are in worst case need to use the smallest coin angain and again.

space: O(t/min(n)) we are going to have the number of recursive lap, so the height of the tree as call in the call stack.


So we can do better by using an memoizing cache. to avoid to compute two time the same node. And so reducing the time complexity to:

time: O(t * n) we are going to run t time and each time we are going to run through all the coins.
space: O(t) we are going to have a memoizing cache of the size of the targeted amount.

*/

private final static int VALIDE = 0;
private final static int INVALIDE = -1;


public int coinChange(int[] coins, int amount) {
	int[] cache = new int[amount + 1]; 

	return this.dfs(coins, amount, cache);
   
}

/*

[5,3,2,1], amount = 2
       ^

cache = 0  1  1
        0  1  2
nbCoins= 0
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







