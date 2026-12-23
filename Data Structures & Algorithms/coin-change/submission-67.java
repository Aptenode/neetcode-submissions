class Solution {


/*

	time: O(t*m) where t is the amount and m the nb coins
	space: O(t) the target amount
*/


/*
  5   a=0
      ^

   0 1 1 2
   0 1 2 3
         ^

*/


public int coinChange(int[] coins, int amount) {
	int max = amount + 1;
	int[] dp = new int[max];

	Arrays.fill(dp, max);

	dp[0] = 0;

	for(int i = 1; i <= amount; i++) {
		for(int coin: coins) {
			int current =  i - coin;
			
			if(current >= 0) {
				dp[i] = Math.min(dp[i], dp[current] + 1);
			}
		}
	}


	if(dp[amount] == max) {
		return -1;
	}

	return dp[amount];
}
}
