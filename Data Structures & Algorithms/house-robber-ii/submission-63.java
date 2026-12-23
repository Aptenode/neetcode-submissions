class Solution {

/*


 2  9  8  3 
 ^
 0  1  2  3
  
 12 12 8  3     



 9  8  3  6  
 ^
 15 14  6  6
           
time:O(n)
space: O(n)



*/

private final int EMPTY = -1;


public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}


	int[] neighbor1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] neighbor2 = Arrays.copyOfRange(nums, 1, nums.length);

	int[] cache = new int[nums.length - 1];
	Arrays.fill(cache, EMPTY);

	int rob1 = this.dfs(neighbor1, 0, cache);
		
	Arrays.fill(cache, EMPTY);
	int rob2 = this.dfs(neighbor2, 0, cache);

	return Math.max(rob1, rob2);
}

/*

 2  9  8  3 
 ^
 0  1  2  3
  
 12 12  8  3   

*/

private int dfs(int[] houses, int index, int[] cache) {
	if(index == houses.length) {
		return 0;
	}

	if(cache[index] != EMPTY) {
		return cache[index];
	}

	int rob1 = this.dfs(houses, index + 1, cache);

	int rob2 = houses[index];

	if(index + 2 <= houses.length) {
		rob2 +=  this.dfs(houses, index + 2, cache);
	}

	
	cache[index] = Math.max(rob1, rob2);
	return cache[index];
}

}














