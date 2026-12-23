class Solution {
public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}
	
	int[] list1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] list2 = Arrays.copyOfRange(nums, 1, nums.length);

	int rob1 = this.robNeighborhood(list1);
	int rob2 = this.robNeighborhood(list2);

	return Math.max(rob1, rob2);
}

private int robNeighborhood(int[] nums) {
	if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int[] dp = new int[nums.length];

	dp[0] = nums[0];
	dp[1] = Math.max(nums[0], nums[1]);


	for(int i = 2; i < nums.length; i++) {
		dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
	}

	return dp[nums.length - 1];
}

}
