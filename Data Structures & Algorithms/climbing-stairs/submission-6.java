class Solution {

public int climbStairs(int n) {
    int[] cache = new int[n + 1];



	return this.dfs(n, 0, cache);    
}
/* n=3
          0
        /  \
       1    2
      / \  / \
     1 (2)(1) 2
    /\
  (1) 2


0 1 2 3 4 5 6
*/
private int dfs(int n, int sum, int[]cache) {
    if(sum > n) {
        return 0;
    }
    if(cache[sum] != 0) {
        return cache[sum];
    }

    if(sum == n) {
        return 1;
    }

    int left = this.dfs(n, sum + 1, cache);
    int right = this.dfs(n, sum + 2, cache);

    cache[sum] = left + right;  
    return left + right;         
}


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