class Solution {

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}
	int[] sample1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] sample2 = Arrays.copyOfRange(nums, 1, nums.length);

	int rob1 = this.robNeighborhood(sample1);
	int rob2 = this.robNeighborhood(sample2);

	return Math.max(rob1, rob2);
}

/*

10 ,9,8, 3
      ^
0   1 2  3

10  10


*/

private int robNeighborhood(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int[] cache = new int[nums.length];

	cache[0] = nums[0];
	cache[1] = Math.max(nums[0], nums[1]);
	
	for(int i = 2; i < nums.length; i++) {
		cache[i] = Math.max(cache[i - 1], nums[i] + cache[i - 2]);
	}

	
	return cache[nums.length - 1];
}


/*

	
2,9,8,3
 ^
0 1 2 3

9,8,3,6





*/

private int robNeighborHood(int[] nums, int index, int[] cache) {
	if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	if(index >= nums.length) {
		return 0;
	}

	if(index == nums.length - 1) {
		return nums[index];
	}
	
	if(cache[index] != -1) {
		return cache[index];
	} 
	


	int other = this.robNeighborHood(nums, index + 1, cache);
	int rob =  nums[index] + this.robNeighborHood(nums, index + 2, cache);

	int res = Math.max(other, rob);

	cache[index] = res;

	return res;
}

}













