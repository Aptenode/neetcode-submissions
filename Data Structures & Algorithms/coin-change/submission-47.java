class Solution {

/*
I'm thinking of using recursivity to generate the decision tree and so all the possibilities.
I'm thinking of DP with an top down approach first. And so I'm gonna try to reach the target from zero.
With recursivity each time i'm gonna discover each path by compute the current val and each coin.
If at any moment i reach the target i return 1, else if I return -1.

time: O(n^(m/s)) where n is the number of coins, and m the target that we are looking for and s the smallest coin
space: O(m/s) where m is the target amount and s the value of the smallest coin.

But I can do better i think by using a memoising cache to avoid comput two time the same node.

Reducing complexity to:
time: O(m/s). I'm going to compute node once. And so the worst case is the time to reach the target with the smallest coin.
space: O(m/s)

1,5,10 t=12 
^

1 2 3 4 5 6 7 8 9 10 11 12
                   2 2  1

current=

*/

private final static int VALIDE = 0;
private final static int INVALIDE = -1;

public int coinChange(int[] coins, int amount) {
	int[] cache = new int[amount + 1];    

	Arrays.fill(cache, -2);

	return this.dfs(coins, amount, 0, cache);
}


/*
 1  2233300 t=2
 ^
sum=0
-1  1 -1 -1 -1  -1  -1  -1 
 0  1  2  3  4  5  6  7  8  9  10  11  12



*/

private int dfs(int[] coins, int amount, int sum, int[] cache) {
	if(sum < 0 || sum > amount) {
		return INVALIDE;
	}

	if(sum == amount) {
		return VALIDE;
	}

	if(cache[sum] != -2) {
		return cache[sum];
	}

	int nbCoins = Integer.MAX_VALUE;	

	for(int coin: coins) {
		int tmp = this.dfs(coins, amount, sum + coin, cache);
		if(tmp != INVALIDE) {
			nbCoins = Math.min(nbCoins, tmp);
		}
	}
	
	if(nbCoins == Integer.MAX_VALUE) {
		cache[sum] = INVALIDE;
	} else {
		cache[sum] = nbCoins + 1;
	}

	return cache[sum];
}




}





