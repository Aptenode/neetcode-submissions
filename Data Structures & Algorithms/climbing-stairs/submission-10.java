class Solution {

//time: O(2^(n/2)) where n is the number of node of my graph, and so by using cache, i'm avoiding to redo all the run
//space: O(n) using and array that store the result of the n nodes. And recursively we have in worst case a graph with the heigh of O(h) so O(n)  
public int climbStairs(int n) {
    
    if(n <= 3) {
        return n;
    }

    int[] dp = new int[n + 1];
    dp[1] = 1;
    dp[2] = 2;


    for(int i = 3; i < dp.length; i++) {
        dp[i] = dp[i - 1] + dp[i - 2];
    }
    return dp[n];
}



/* 
n=4

1 + 1 + 1 + 1
2 + 1 + 1
1 + 2 + 1
1 + 1 + 2
2 + 2

0  1  2  3  0
0  1  2  3  4  5


          0
        /  \
       1    2
      / \  / \
     1 (2)(1) 2
    /\
  (1) 2


0 1 2 3 4 5 6
*/


// //time: O(2^n) where n is the number of stairs
// //space: O(n) where n is the height of the graph ans so the number in the call stack, O(h) => O(n)
// public int climbStairs(int n) {
// 	return this.dfs(n, 0);    
// }

// /*
// 	n=3

// 	 0
// 	/  \
//        1    2
//       / \  / \
//      1 (2)(1) 2
//     /\
//   (1) 2
// */

// private int dfs(int n, int sum) {
// 	if(sum > n) {
// 		return 0;
// 	}
// 	if (sum == n) {
// 		return 1;
// 	}

// 	int left = this.dfs(n, sum + 1);
// 	int right = this.dfs(n, sum + 2);

// 	return left + right;
// }

}