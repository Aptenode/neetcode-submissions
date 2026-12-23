class Solution {

/*

[9,1,4,2,3,3,7]
   i 
             j 
[1,4,2,3,2,2,1]

 0 1 2 3 4 5 6


record=4

time:O(n*m) 
space: O(n)
*/

public int lengthOfLIS(int[] nums) {
	int[] dp = new int[nums.length];

	Arrays.fill(dp, 1);
	int record = 1;	

	for(int i = nums.length - 1; i >= 0; i--) {
		int start = nums[i];
		for(int j = i + 1; j < nums.length; j++) {
			int current = nums[j];
			if(start < current) {
				dp[i] = Math.max(dp[i], dp[j] + 1);
			}
			
		}
		record = Math.max(record, dp[i]);
	}

	return record;
}
}
