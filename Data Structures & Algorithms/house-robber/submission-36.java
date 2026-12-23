class Solution {


/*
  From the Bottom up approch with the memoizing cache, I think we can use an optimised way to do it in time O(n) and space O(1). By removing the cache and use only primitive values;

*/


public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int nMinus2 = nums[0];
	int nMinus1 = Math.max(nums[0], nums[1]);
	int rob = 0; 

	for(int i = 2; i < nums.length; i++) {
		rob = Math.max(nMinus1, nums[i] + nMinus2);
		nMinus2 = nMinus1;
		nMinus1 = rob;
	}

	return rob;
}

// public int rob(int[] nums) {
// 	int[] cache = new int[nums.length];
// 	Arrays.fill(cache, -1);
// 	return this.dfs(nums, nums.length - 1, cache); 
// }

// private int dfs(int[] nums, int index, int[] cache) {

// 	if(index < 0) {
// 		return 0;
// 	}

// 	if(index == 0) {
// 		return nums[index];
// 	}

// 	if(cache[index] != -1) {
// 		return cache[index];
// 	}


// 	int rob = nums[index] + this.dfs(nums, index - 2, cache);

// 	int other = this.dfs(nums, index - 1, cache);


// 	cache[index] = Math.max(rob, other);

// 	return cache[index];
// }
}
