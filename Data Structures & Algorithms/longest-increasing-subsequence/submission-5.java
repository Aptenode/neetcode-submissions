class Solution {
/*
I'm thinking of DP, I'm going to start at the end of the array. And i'm going to move two pointers, the first is going to define the start point the second is going to run through the right values one by one. With a memoizing cache i'm gonna store the record of the current value. Meaning if the current value is Superior than the right values, i'm gonna store one, if it's inferior to the two other value on its right i'm gonna store itself so 1 + the 2.


time: O(n^2) where n is the number of input array. we are going to run through each, and each time run through all the other at the end.

space: O(n) we are going to store all the input value to the cache

*/

/*
     9  1  4  2  3  3  7
       j
     i
     0  1  2  3  4  5  6
     
     1  4  2  3  2  2  1

*/

public int lengthOfLIS(int[] nums) {

	int[] dp = new int[nums.length];
	int record = 1;
	Arrays.fill(dp, 1);

	for(int i = nums.length - 1; i >= 0; i--) {
		int leftNum = nums[i];
		for(int j = i + 1; j < nums.length; j++){
			int rightNum = nums[j];
			if(leftNum < rightNum) {
				dp[i] = Math.max(dp[i], dp[j] + 1);
				record = Math.max(record, dp[i]);
			}
			
		}
	}
 
 	return record;   
}
}
