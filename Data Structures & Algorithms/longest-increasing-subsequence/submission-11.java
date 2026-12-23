class Solution {

/*     
    time: O(n^2)
    space: O(n)



9,1,4,2,3,3,7
  i
        j
1,4,2,3,2,2,1

maxLIS=2;
*/

public int lengthOfLIS(int[] nums) {

	int maxLIS = 1;
	int[] dp = new int[nums.length];
	Arrays.fill(dp, 1);

	for(int i = nums.length - 1; i >= 0; i--) {
		for(int j = i + 1; j < nums.length; j++) {
			if(nums[i] < nums[j]) {
				dp[i] = Math.max(dp[i], 1 + dp[j]);
				maxLIS = Math.max(maxLIS, dp[i]);
			}

		}
	}

	return maxLIS;
}
}
