class Solution {



/*
Now we the Bottom up approach we can think of an optimization to avoid using cache memoization and so keep the same time complexity O(n) 
but reducing the space complexity to O(1), using only primitive value; 
nums 1,1,3,3 


  1  1  3  3
           ^
  0  1  2  3
previousRobbedHouse=1 
otherHouse=1
choice=4
*/


public int rob(int[] nums) {
   if(nums.length < 2) {
        return nums[0];
   }
   if(nums.length <= 2) {
        return Math.max(nums[0],nums[1]);
   }
    int houseMinus2 = nums[0];
    int houseMinus1 = Math.max(nums[0], nums[1]);
    int choice = 0;

    for(int i = 2; i < nums.length; i++) {
        choice = Math.max(houseMinus1, nums[i] + houseMinus2);
        houseMinus2 = houseMinus1;
        houseMinus1 = choice;
    }

    return choice;
}




/*
Now we can think of a better approach, Bottom Up, i'm think of doing it recursively to avoiding the call stack sollicitation

nums 1,1,3,3


                3
              /   \
              1    1

              3
              /
              1

              1

              1    
   1 1 3 3
         ^
   0 1 2 3

dp 1 1 4


*/
// public int rob(int[] nums) {
//     if(nums.length < 2) {
//         return nums[0];
//     }
//     int[] dp = new int[nums.length];

//     dp[0] = nums[0];
//     dp[1] = Math.max(nums[0], nums[1]);

//     for(int i = 2; i < nums.length; i++) {
//         dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
//     }
//     return dp[nums.length - 1];
// }

/*

By using the Top down approche with cache memoization, we cache the compute of each house, and so we compute once per house so the time complexity is reducing to O(n) where n is the number of houses
we fill the arrays with -1 so the real time complixty is O(n) + O(n) => O(n)
And space is O(n), where in worst case, the call stack is going to have the nb of hourses as call.

nums 1,1,3,3


                3
              /   \
              1    1

              3
              /
              1

              1

              1    

*/



// public int rob(int[] nums) {
//     int[] cache = new int[nums.length];
//     Arrays.fill(cache, -1);
//     return this.dfs(nums, nums.length - 1, cache);
// }


// private int dfs(int[] nums, int index, int[] cache) {
//     if(index < 0) {
//         return 0;
//     }
//     if(index == 0) {
//         return nums[index];
//     }
//     if(cache[index] != -1) {
//         return cache[index];
//     }


//     int rob = nums[index] + this.dfs(nums, index - 2, cache);
//     int other = this.dfs(nums, index - 1, cache);

//     cache[index] = Math.max(rob, other);

//     return Math.max(rob, other);
// }







/*
 I'm thinking of using Top Down approach and so to doing that i'm going to use DFS. The time complexity is going to be
 ? i don't know before doing the implementation
 After i'm thinking of something in time O(2^n) space: O(n) where we can have in worst case all the nodes in the call stack 

nums 1,1,3,3


                3
              /   \
              1    1

              3
              /
              1

              1

              1    

*/


// public int rob(int[] nums) {
//     return this.dfs(nums, nums.length - 1);
// }


// private int dfs(int[] nums, int index) {
//     if(index <= 0) {
//         return 0;
//     }

//     int rob = nums[index] + this.dfs(nums, index - 2);
//     int other = this.dfs(nums, index - 1);

//     return Math.max(rob, other);
// }


}
