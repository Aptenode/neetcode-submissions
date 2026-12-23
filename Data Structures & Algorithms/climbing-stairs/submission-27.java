class Solution {

    /*
                2
               /  \
              -1   -2
              /    
             -1


                3
               /  \
              -1   -2
              / \   \
             -1  -2  -1
             /
            -1

                  4
               /      \
              -1      -2
            /   \      /    \
           -1   -2    -1     -2
         / \     /    /
       -1   -2  -1   -1
       /
       -1
      
    */

/*
We can do better with the Bottom Up approach to reduce the space complexity to O(1)

n=4

  0 1 2 3 4
          ^
nMinus1 = 5;
nMinus2 = 3;
current = 5;
*/

public int climbStairs(int n) {
    if (n < 3) {
        return n;
    }
    int nMinus1 = 2;
    int nMinus2 = 1;
    int current = 0;

    for(int i = 3; i <= n; i++) {
        current = nMinus1 + nMinus2;
        nMinus2 = nMinus1;
        nMinus1 = current;
    }
    return current;
}

/*

So because we did it recursively we can think of a easiest implementation and do it recursively, and so avoiding call stack sollicitation/exploitation,
to do it we can use the approach bottom up and so iteratively with a cache we can successfully do it on time O(n) and space O(n) 
The mathematical solution is to say that dp[i] = dp[i - 1] + dp[i - 2];


    n=4

    0 1 2 3 4
            ^
dp=   1 2 3 5

*/

// public int climbStairs(int n) {
//     if(n < 3) {
//         return n;
//     }
    
//     int[] dp = new int[n + 1];
    
//     dp[1] = 1;
//     dp[2] = 2;

//     for(int i = 3; i <= n; i++) {
//         dp[i] = dp[i - 1] + dp[i - 2];
//     }

//     return dp[n];
// }
/*
    So because of the stack overflow we have to think of how avoiding it, we can use a memoizing cache to store the values already computes, 
    And so with the cache it's going to be in terme of time complexity O(n) we do the compute for each stairs only once and it's stil O(n) in terme of space corresponding of the height of the tree
*/

// public int climbStairs(int n) {
//     int[] cache = new int[n + 1];
//     return this.dfs(n, cache);
// }

// private int dfs(int n, int[] cache) {
//     if (n < 0) {
//         return 0;
//     }
//     if(n == 0) {
//         return 1;
//     }

//     if(cache[n] != 0) {
//         return cache[n];
//     }

//     int left = this.dfs(n - 1, cache);
//     int right = this.dfs(n - 2, cache);

//     cache[n] = left + right;

//     return left + right;   
// }




/*
I'm thinking of doing it with a dfs, with an approach Top Down, the time complexity is O(2^n), where n is the number of step, 
and  space complexity is going to be O(h) => O(n) where for maximum we are going to have the number of steps as call in the call stack and so the deepth of the tree
That can create a stack overflow
*/
    // public int climbStairs(int n) {
    //     return this.dfs(n);
    // }

    // private int dfs(int n) {
    //     if(n < 0) {
    //         return 0;
    //     }
    //     if (n == 0) {
    //         return 1;
    //     }

    //     int left = this.dfs(n - 1);
    //     int right = this.dfs(n - 2);

    //     return left + right;
    // }
}













