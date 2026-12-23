class Solution {

/*

I'm thinking of dynamic programming, and first using a Top down approach. I'm thinking of using a decision tree. I'm gonna with recursivity, run through the input array. With and index, check if i reach out the boundari, return 0 if we reach it. else if we reach the exact boundari we can return the value behind. We are computed each path and return the best between the current value of the index + the result of the index + 2 (or - 2) or the result behind index + 1 (or index - 1).
We can use a memoizing cache to store the computed node.


			2,9,8,3,6

                       6
                   /       \
                  3        14
                /  \        / \
               8   12      9   16
             / \
            9  10
          / 
         2

*/


/*
  2  9  8  3  6
        2     1
      
  0  1  2  3  4
=-1 -1 10 -1 -1


*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	}

	int nMinus2 = nums[0];
	int nMinus1 = Math.max(nums[0], nums[1]);
	int current = nMinus1;

	for(int i = 2; i < nums.length; i++) {
		current = Math.max(nMinus1, nums[i] + nMinus2);
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;
}

private int dfs(int[] nums, int index, int[] cache) {
	if(index < 0) {
		return 0;
	}

	if(index == 0) {
		return nums[index];	
	}

	if(cache[index] != -1) {
		return cache[index];
	}


	int rob = nums[index] + this.dfs(nums, index - 2, cache);
	int other = this.dfs(nums, index - 1, cache);

	int value = Math.max(rob, other);
	
	cache[index] = value;

	return value;
}

}






