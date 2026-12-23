class Solution {

/*

time: O(n)
space: O(n)


1  2  4  6

0  1  2  3



2  1  
^
0  1  2  3

postFix=2





*/


public int[] productExceptSelf(int[] nums) {
	int[] cache = new int[nums.length];

	cache[0] = 1;

	for(int i = 1; i < nums.length; i++) {
		cache[i] = nums[i - 1] * cache[i - 1];	
	}

	int postFix = 1;

	for(int i = nums.length - 1; i >= 0; i--) {
		cache[i] = cache[i] * postFix;
		postFix = postFix * nums[i];
	}

	return cache;
}
}  
