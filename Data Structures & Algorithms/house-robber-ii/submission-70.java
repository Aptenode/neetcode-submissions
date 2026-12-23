class Solution {

/*     
    time: O(n)
    space: O(n)


[2,9,8,3,6]
2,9,8,3,
9,8,3,6

1 split the input in 2 input.
Dfs to find max on both
return the max.
     

2,9,8,3,
^


*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int[] houses1 = Arrays.copyOfRange(nums, 0, nums.length - 1);
	int[] houses2 = Arrays.copyOfRange(nums, 1, nums.length);

	Integer[] dp = new Integer[nums.length - 1];

	int rob1 = dfs(houses1, houses1.length - 1, dp);				
	
	Arrays.fill(dp, null);

	int rob2 = dfs(houses2, houses2.length - 1, dp);				

	return Math.max(rob1, rob2);
}

/*
h1=2,9,8,3,
h2=9,8,3,6

  2  9  8  3
           1
  0  1  2  3  
  2  9  10 .    

*/

private int dfs(int[] houses, int index, Integer[] dp) {
	if(index < 0) {
		return 0;
	}

	if(dp[index] != null) {
		return dp[index];
	}

	int rob1 = dfs(houses, index - 1, dp);

	int rob2 = houses[index] + dfs(houses, index - 2, dp);	
	
	dp[index] = Math.max(rob1, rob2);

	return dp[index];
}

}
