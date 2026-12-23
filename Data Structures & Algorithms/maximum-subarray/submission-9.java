class Solution {
/*
Because it's saying that we are looking for a contiguous subarray, i'm thinking of DP an the Bottom up approach with only primitive variable.

      2,-3,4,-2,2,1,-1,4
                       ^
 
sum 8

max 8


We are running through the input array and  use two variable instantiate to the first input array. We are starting the loop at index 1.
And each time we have to update the sum variable to keep track of the current suits sum or the new begining. So i have to compare sum = Math.max(sum, nums[i] + sum). In parallele i storing the record of the highest sum from the bigining. And return it at the end


time: O(n) where n is the number element of the input we run through it once.

space: O(1) we are using only primitive variable so it's fixe.

*/


/*

      2,-3,4,-2,2,1,-1,4
                       ^
 
sum 8

max 8
*/
public int maxSubArray(int[] nums) {
    
	int sum = nums[0];
	int maxSum = nums[0];

	for(int i = 1; i < nums.length; i++) {
		sum = Math.max(nums[i], sum + nums[i]);

		maxSum = Math.max(maxSum, sum);
		
	}

	return maxSum;
}
}
