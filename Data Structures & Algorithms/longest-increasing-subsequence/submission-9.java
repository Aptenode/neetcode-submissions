class Solution {

/*
I'm thinking of using DP and BottomUp approach, I'm gonna use two nested loop. Main loop is going to run through the array backward, and the second loop is going to run through the right values  of the start point.
And so each time we are going to store in a cache the best option of the current element a the start point index.
Each time i have two option, begin a new suit so start at one. or take one + best cache value on the right. I can take the cache value on the right only if the input value on my right is higher than my self.

     9  1  4  2  3  3  7
                       j
                    i
     1  1  1  1  1  1  1

time: O(n^2) we are going to run two each value twice each time due to nested loop.
space : O(n): we are going to store the input length as cache.

*/


/*

     9  1  4  2  3  3  7
        j
     i

     0  1  2  3  4  5  6

     1  4  2  3  2  2  1


suitRecord=2
*/

public int lengthOfLIS(int[] nums) {
	int[] dp = new int[nums.length];
	int suitRecord = 1;

	Arrays.fill(dp, 1);

	for(int i = nums.length - 1; i >= 0; i--) {
		int startPoint = nums[i];

		for(int j = i + 1; j < nums.length; j++) {
			int currentPoint = nums[j];

			if(startPoint < currentPoint) {
				dp[i] = Math.max(dp[i], 1 + dp[j]);
			}

		}
		suitRecord = Math.max(suitRecord, dp[i]);
	}

	return suitRecord;
}
}
