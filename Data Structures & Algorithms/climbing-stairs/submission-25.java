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
    So because of the stack overflow we have to think of how avoiding it, we can use a memoizing cache to store the values already computes, 

*/

public int climbStairs(int n) {
    int[] cache = new int[n + 1];
    return this.dfs(n, cache);
}

private int dfs(int n, int[] cache) {
    if (n < 0) {
        return 0;
    }
    if(n == 0) {
        return 1;
    }

    if(cache[n] != 0) {
        return cache[n];
    }

    int left = this.dfs(n - 1, cache);
    int right = this.dfs(n - 2, cache);

    cache[n] = left + right;

    return left + right;   
}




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













