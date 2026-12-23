class Solution {


/*

I'm thinking of using DP with a iterative approach so Top dow.
I'm gonna start at the current amount and each discover path by running through coins, and substract coins value to the amount.
First i'm gonna check if the current amount is equal to 0 to validate the path, else if it's inferior to zero 'im gonna invalide the path.

time: O(n^(t/s)) where n is the number of coins, t is the amount target and s the smallest coin
space: O(t/s) we are going to have the target amount divide by the smallest coin as nb call in the call stack.

We can notice that is going to be to much.
We can do better with a memoizing cache. and so compute only time each node reducing the time complexity to:
time: O(t*n)
space: O(t/s)


*/




private final static int VALIDE = 0;
private final static int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	int[] cache = new int[amount + 1];

	return this.dfs(coins, amount, cache);
}


/*
   5,2,1  t=3
       ^ 

   0  1  0  2

   0  1  2  3
            1
nbCoins=34232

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












