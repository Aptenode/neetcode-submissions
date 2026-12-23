class Solution {

/*
I'm thinking of DP, with Bottom approach, because we are speaking of best contigus suits to find I'm not thinking of using recursivity and top down approach, i would be counter productive.

time: O(n), where n is the length of the input, we are going to run through it once.
space: O(n), we are going to store the minimum value and maximum in two caches of the size of the input's length. O(n) + O(n) => O(2n) => O(n)


*/

/*

   [2  4  -3  5]
              ^ 
max 2  8  -3
min 2  4 -24
    0  1   2  3


n1=-12
n2=-24
min=-24
max=-3
record=8;

*/

public int maxProduct(int[] nums) {

	int[] minCache = new int[nums.length];
	int[] maxCache = new int[nums.length];

	minCache[0] = nums[0];
	maxCache[0] = nums[0];
	int record = nums[0];

	for(int i = 1; i < nums.length; i++) {
		int current = nums[i];

		int num1 = current * minCache[i - 1];
		int num2 = current * maxCache[i - 1];

		int min = Math.min(num1, num2);
		int max = Math.max(num1, num2);
		
		minCache[i] = Math.min(current, min);
		maxCache[i] = Math.max(current, max);

		record = Math.max(record, maxCache[i]);
	}	

	return record;
}
}
