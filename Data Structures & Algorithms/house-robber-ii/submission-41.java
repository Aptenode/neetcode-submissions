class Solution {

/*

I'm thinking of using a Top Down approach with an memoizing cache to store the computing of a node. Due to the constraint of the circle and so that the first house and the last can't be used at the same time, i'm going to split the input in two list, each one excluding the first house or the second. I'm going after that to run through the list recursivly. And for each index, i'm going to think of robb the current house and the house at the current index - 2 or the next house. And storing it in the cache.


time: O(n), where n is the number of houses from the input, we are going to compute each one one time.
space: O(n), where we store the compute of the robb in a cache that at the end is going to be of the length of n. And in the call stack in worst case we are going two have n call in it (if we choose the option two check the next house, so - 1 from the previous index).



			0
                     /     \
                   -1       -2
                  /  \     /  
                 -1  -2   -1 
		/
	      -1
2,9,8,3
^
0 1 2 3

9,8,3,6

*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}
	
	int[] cache = new int[nums.length - 1];
	Arrays.fill(cache, -1);
	int[] sample1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] sample2 = Arrays.copyOfRange(nums, 1, nums.length);

	int rob1 = this.robNeighborHood(sample1, 0, cache);

	Arrays.fill(cache, -1);

	int rob2 = this.robNeighborHood(sample2, 0, cache);
	
	return Math.max(rob1, rob2);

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













