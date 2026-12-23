class Solution {

/*     
    time: O()
    space: O()

[2,9,8,3,6]
h1=[2,9,8,3]

h2=[9,8,3,6] 
    ^
dp=   146 6
    0 1 2 3  




*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	} 

	int[] houses1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] houses2 = Arrays.copyOfRange(nums, 1, nums.length);
	int[] dp = new int[houses1.length]; 
	Arrays.fill(dp, -1);
	int rob1 = this.dfs(houses1, 0, dp);
	Arrays.fill(dp, -1);
	int rob2 = this.dfs(houses2, 0, dp);

	return Math.max(rob1, rob2);
}

/*

h1=[2  9  8  3]
    ^
dp=[12 12  8  3]
    0  1  2  3

*/

private int dfs(int[] houses, int index, int[] dp) {
	if(index >= houses.length) {
		return 0;
	}

	if(dp[index] != -1) {
		return dp[index];
	}

	int rob1 = this.dfs(houses, index + 1, dp);

	int rob2 = houses[index] + this.dfs(houses, index + 2, dp);

	dp[index] = Math.max(rob1, rob2);
	
	return dp[index];
}

}
