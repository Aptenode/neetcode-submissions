class Solution {
public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0] ,nums[1]);
	}

	int[] cache = new int[nums.length];
	Arrays.fill(cache, -1);

	return this.dfs(nums, nums.length - 1, cache);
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


	int left = nums[index] + this.dfs(nums, index - 2, cache);
	int right = this.dfs(nums, index - 1, cache);


	cache[index] = Math.max(left, right);


	return cache[index];
}
}
