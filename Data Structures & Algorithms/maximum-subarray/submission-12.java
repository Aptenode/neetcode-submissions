class Solution {

/*
I'm thinking of an solution with brute force, in DP with Top Down approach by generating the decision tree and so all possibilities. with a complexity of 2^n we could use a cache to reduce it to O(n) we call stack usage.

We can think of a better option, with iterative approache Bottom Up to avoid the risk of stack overflow.
We can use a main loop, with primitive variable, each time think of continuing the current sum or stating it again.
And i'm gonna get a variable to store the new record each time.

And so by doing that we are going to have:

time: O(n) we are running through each input's values once.
space: O(1) we are using only primitive variable so it's fix


2,-3,4,-2,2,1,-1,4
                 ^
0  1 2  3 4 5  6 7


sum=8
max=8




*/


public int maxSubArray(int[] nums) {
	int sum = nums[0];
	int max = nums[0];

	for(int i = 1; i < nums.length; i++) {
		sum = Math.max(nums[i], sum + nums[i]);

		max = Math.max(max, sum);
	}

	return max;
}
}











