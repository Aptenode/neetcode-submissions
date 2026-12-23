class Solution {


/*
I'm thinking of doing it first with Bottom down approach.
It is the same problematic than with the House robber I
But i have to deal with the constrains of the first and last hour are neighbors.
I have the intuition, the guess that I have to use a Set<Integer> in addition to the cache if i want to know if i reach the end.
I think it's bad idea finally


          2 9 8 3 6
          0 1 2 3 4
          left is always -1
          right is always -2
                                   4
                                /     \
                               3       2
                            /   \      /  \
                            2    1     1   0-X 
                          /\     /
                         1  0-X  0


    By doing the tree with index, i thinking of only not allowing the  index 0 to be take in the compute if we come from a rob so -2
    I have the feeling than we can do it in the compute only if we comme from not a rob and so -1.
    So i would have maybe to add in my dfs an additionnal parameters to know if from recursion i come from a rob or not.
    And so if i reach the 0 index i can take it if I come from a -1, else if i return 0.
    That can work because if I come from begining by rob index 3 i'm allowed to rob it.
    So instead of have an additionnal parameters to know if from recursion i come from a rob or not, i think i need to know if i rob the first or last house so index 4
    Same if i start to rob from the index 2, i need to know if robbed index 4 or not to know if i can rob in addition index 0.
    So in addition to the cache to store the compute of each index, i need to store the path, and so my intuition of the Path seem to works.
    Bu i have to back track it for each path, i don't want to pollute it from one path to another


    I'm thinking of doing it in time O(n) space O(n) 

*/


/*

Now i'm thinking off the last optimisation ever for the space in O(1) by using only primitive values.
*/

public int rob(int[] nums) {
    if(nums.length == 1) {
        return nums[0];
    } else if(nums.length == 2) {
        return Math.max(nums[0], nums[1]);
    }

    int[] cluster1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
    int[] cluster2 = Arrays.copyOfRange(nums, 1, nums.length);

    int rob1 = this.robNeighborHood(cluster1);
    int rob2 = this.robNeighborHood(cluster2);

    return Math.max(rob2, rob1);
}

private int robNeighborHood(int[] cluster) {
    if(cluster.length == 2) {
        return Math.max(cluster[0], cluster[1]);
    }

    int nMinus2 = cluster[0];
    int nMinus1 = Math.max(cluster[0], cluster[1]);
    int bestRob = 0;

    for(int i = 2; i < cluster.length; i++) {
        bestRob =  Math.max(nMinus1, cluster[i] + nMinus2);
        nMinus2 = nMinus1;
        nMinus1 = bestRob;
    }

    return bestRob;
}



/*
Now i'm thinking of the approach Bottom Up with memoization cache, that avoid to based our algorithm on call stack.



*/


// public int rob(int[] nums) {
//     if (nums.length == 1) {
//         return nums[0];
//     } else if (nums.length == 2) {
//         return Math.max(nums[0], nums[1]);
//     } 

//     int[] cluster1 = Arrays.copyOfRange(nums, 0, nums.length - 1); 
//     int[] cluster2 = Arrays.copyOfRange(nums, 1, nums.length);

//     int rob1 = this.robNeighborhood(cluster1);
//     int rob2 = this.robNeighborhood(cluster2);

//     return Math.max(rob1, rob2);
// }

// private int robNeighborhood(int[] cluster) {
//     if(cluster.length == 2) {
//         return Math.max(cluster[0], cluster[1]);
//     }

//     int[] dp = new int[cluster.length];
//     dp[0] = cluster[0];
//     dp[1] = Math.max(cluster[0], cluster[1]);

//     for(int i = 2; i < cluster.length; i++) {
//         dp[i] = Math.max(dp[i - 1], cluster[i] + dp[i - 2]);
//     }

//     return dp[cluster.length - 1];
// }


/*
      3 4 3
      ^
      c1 =  3  4
      c2 =  4  3
            ^
            0  1
cache=     -1 -1
*/
// public int rob(int[] nums) {
//     if(nums.length == 1) {
//         return nums[0];
//     } else if (nums.length == 2) {
//         return Math.max(nums[0], nums[1]);
//     }

//     int[] cluster1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
//     int[] cluster2 = Arrays.copyOfRange(nums, 1, nums.length);
//     int[] cache = new int[nums.length - 1];
//     Arrays.fill(cache, -1);
//     int rob1 = this.dfs(cluster1, cluster1.length - 1, cache);
//     Arrays.fill(cache, -1);
//     int rob2 = this.dfs(cluster2, cluster2.length - 1, cache);

//     return Math.max(rob1, rob2);
// }

/*
      3 4 3
        ^
      0 1 2
      c1 = 3 4
*/



// private int dfs(int[] cluster, int index, int[] cache) {
//     if(index < 0) {
//         return 0;
//     }
//     if(index == 0) {
//         return cluster[index];
//     }

//     if(cache[index] != -1) {
//         return cache[index];
//     }

//     int rob = cluster[index] + this.dfs(cluster, index - 2, cache);
//     int other = this.dfs(cluster, index - 1, cache);

//     cache[index] = Math.max(rob, other);

//     return cache[index];
// }
}
