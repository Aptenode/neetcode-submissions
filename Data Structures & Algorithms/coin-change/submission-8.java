class Solution {

    /*
    I'm going to use top down approach. I'm gonna use dfs with backtracking in addition to cache memoization
    I could have thought of using greedy approach but it can't work. I have to generate the decision tree.

        [1,3,4,5] t=7
                     7
                  / | | \
                 6  4 3  2
               /||\
              5 32 1
    
    time: O(n^t/l) where n is the number of coins, t the target and l the lowest coin.
    space: O(t/l) in worst case we are going to have in terme of height for our tree and so the nb of call in the callstack,
    the target divide by the lowest coin from the input 

    */



    public int coinChange(int[] coins, int amount) {
        if(amount == 0) {
            return 0;
        }
        int[] cache = new int[amount + 1];
        return dfs(coins, amount, cache);

    }

    /*
    
        [1,5,10] t= 12
                    12
                /   |   \
               11   8    2
            / | \
          10  6  1
        /|\
       9 5 0
    */


    private int dfs(int[] coins, int amount, int[] cache) {
        if(amount < 0) {
            return -1;
        }

        if(amount == 0) {
            return 0;
        }
        if(cache[amount] != 0) {
            return cache[amount];
        }
        int minAmount = Integer.MAX_VALUE;

        for(int coin : coins) {
            int tmp = this.dfs(coins, amount - coin, cache);
            if(tmp != -1) {
                minAmount = Math.min(minAmount, tmp);;
            }
            
        }
        if(minAmount == Integer.MAX_VALUE) {
            cache[amount] = -1;
        } else {
            cache[amount] = minAmount + 1;
        }

        return cache[amount];
    }

}
