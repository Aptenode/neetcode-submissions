class Solution {


/*
We are going to use DP with Bottom UP approach, and a cache to avoid computing two time the same node. We are going to start at the end of the array and run backward. each time we are taking a look a the current num, and run through all other index on its right in the cache to check if there is Something already compute. if the current num is smaller than the next values to its right, we can include it and try to get the max. else if we ignore it. From that each time we have to run from one value to all of the other so it's O(n) but due to memoizing cache we are finally running through each one once.

time: O(n) where n is the length of the input
space: O(n) we are caching the all the node, so n in the cache.

*/

/*
    9  1  4  2  3  7
                 j
    i
    0  1  2  3  4  5  6
    
    1  4  2  3  2  1  1

record = 4;
*/

public int lengthOfLIS(int[] nums) {
	int[] dp = new int[nums.length];
	int record = 1;
	Arrays.fill(dp, 1);

	for(int i = nums.length - 1; i >= 0; i--) {
		int currentVal = nums[i];
		for(int j = i + 1; j < nums.length; j++) {
			int otherVal = nums[j];
			
			if(currentVal < otherVal) {
				dp[i] = Math.max(dp[i], dp[j] + 1);
			}
			
		}

		record = Math.max(record, dp[i]);

	}
	return record;
}
}