class Solution {

/*
time: O(n)
space: O(n)

2,9,8,3
9,8,3,6


*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int[] houses1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] houses2 = Arrays.copyOfRange(nums, 1, nums.length);
	int[] cache = new int[houses1.length];

	Arrays.fill(cache, -1);


	int rob1 = this.dfs(houses1, houses1.length - 1, cache);

	Arrays.fill(cache, -1);

	int rob2 = this.dfs(houses2, houses2.length - 1, cache);

	return Math.max(rob1, rob2);
}


/* 
   9  8  3  6
            ^
   0  1  2  3
   9  9  12 15

*/

private int dfs(int[] houses, int index, int[] cache) {
	if(index < 0) {
		return 0;
	}

	if(cache[index] != -1) {
		return cache[index];
	}

	int rob1 = houses[index] + this.dfs(houses, index - 2, cache);	
	int rob2 = this.dfs(houses, index - 1, cache);

	cache[index] = Math.max(rob1, rob2);

	return 	cache[index];
}

}
