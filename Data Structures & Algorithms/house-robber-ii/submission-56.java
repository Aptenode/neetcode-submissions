class Solution {

/*

I'm thinking of DP programing, with first Top down approach because the result is not contigus. We have a circular adjacent input so to be able to work with the associated constraints we have to split int two list. The first including the first value of the array and excluding the last, the second array the counter.

I'm going to generate recursivly a decision tree for each list and find the best rob at the end i'm gonna compare between the two list, wich one is the best rob. By using a memoising cache i'm gonna compute a node only once.

   rob1 [2,9,8,3]
   rob2 [9,8,3,6]

      [2  9  8  3]
          ^
   dp  2  9  10 12
       0  1  2  3            

                             /     \
                            12      8
                                   /  \
                                  10   9
                                        \
                                         2


time: O(n) where n is the length of the input, we are going to through it twice, but sequentially so O(2n) => O(n)
space: O(n) where n is the length of input and also the height of the tree that we are going to have as nb call in the call stack.

*/
public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int rob1 = this.robNeighborhood(nums, 0, nums.length - 1);
	int rob2 = this.robNeighborhood(nums, 1, nums.length);

	return Math.max(rob1, rob2);
}

/*

rob1 = 2,9,8,3,6
       ^       ^
rob2 = 9,8,3,6


nums = 9  8  3  6
                ^
       0  1  2  3
dp  =  9  9  12 15

*/

private int robNeighborhood(int[] nums, int start, int end) {
	if(end - start == 2) {
		return Math.max(nums[start], nums[start + 1]);
	}

	int nMinus2 = nums[start];
	int nMinus1 = Math.max(nums[start], nums[start + 1]);
	int current = nMinus1;

	for(int i = start + 2; i < end; i++) {
		current = Math.max(nMinus1, nMinus2 + nums[i]);
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;
}

/*

rob1 = 2,9,8,3
rob2 = 9,8,3,6


nums = 9  8  3  6
                ^
       0  1  2  3
dp  =  9  9  12 15

*/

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

/*

[,6]
 0 1 2 3 4

rob1 = 2,9,8,3
rob2 = 9,8,3,6


nums = 9  8  3  6
                ^
       0  1  2  3
dp  =  9  9  12 15

*/

private int dfs(int[] nums, int node, int[] cache) {
	if (node < 0) {
		return 0;
	}

	if(node == 0) {
		return nums[node];
	}

	if(cache[node] != -1) {
		return cache[node];
	}


	int rob1 = this.dfs(nums, node - 1, cache);

	int rob2 = this.dfs(nums, node - 2, cache) + nums[node];


	cache[node] = Math.max(rob1, rob2);

	return cache[node];
}





}






