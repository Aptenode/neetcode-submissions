class Solution {

/*
	2,-3,4,-2,2,1,-1,4
      ^
sum       -1 4  2 4 5  4 8
max     2  2 4  4 4 5  5 8
*/


public int maxSubArray(int[] nums) {
    
	int sum = nums[0];
	int max = nums[0];


	for(int i = 1 ; i < nums.length ; i++) {
        int currentNum = nums[i];
		sum = Math.max(currentNum, sum + currentNum);
		max = Math.max(max, sum);
	}

	return max;
}




}
