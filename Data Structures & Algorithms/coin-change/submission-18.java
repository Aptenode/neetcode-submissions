class Solution {

    /*
    1,3,4,5 amount = 7

    1  3  4  5
          ^

dp= 0  3  1  3  
    0  1  2  3  
             ^


    I thinking of a solution with a stack to save the progression and each time, but i think we can resume the approch to do BFS. 
    */

    public int coinChange(int[] coins, int amount) {
        int max = amount + 1;
        int[] dp = new int[max];
        
        Arrays.fill(dp, max);

        dp[0] = 0;

        for(int i = 1; i <= amount; i++) {
            for(int coin: coins) {
                int current = i - coin;
                if(current >= 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[current]);
                }
            }

        }
        if(dp[amount] == max) {
            return -1;
        }

        return dp[amount];
    }
}
