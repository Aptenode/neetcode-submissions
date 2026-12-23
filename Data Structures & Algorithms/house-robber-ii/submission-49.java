class Solution {

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int rob1 = this.robNeighborhood(nums, 0, nums.length - 1);
	int rob2 = this.robNeighborhood(nums, 1, nums.length);
	
	return Math.max(rob1, rob2);
}

/*
2 9 8 3 6

2 9 8 3
      ^
0 1 2 4 5

nMinus2=2
nMinus1=9
start=0
end=4

*/


private int robNeighborhood(int[] nums, int start, int end) {
	if(end - start == 1) {
		return nums[start];		
	} else if(end - start == 2) {
		return Math.max(nums[start], nums[start + 1]);
	}

	int nMinus2 = nums[start];
	int nMinus1 = Math.max(nums[start], nums[start + 1]);
	int current = nMinus1;
	

	for(int i = start + 2; i < end; i++) {
		current = Math.max(nMinus1, nums[i] + nMinus2);
        nMinus2 = nMinus1;
        nMinus1 = current;
	}

	return current;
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













