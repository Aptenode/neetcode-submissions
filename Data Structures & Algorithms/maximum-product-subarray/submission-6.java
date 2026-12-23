class Solution {


/*
Im' thinking of doing it with DP and Bottom Up approach because it's contiguous solution to find and so it's counter intuitive to think about it with top down approach becausewe Don't want to backtrack the value during the process. We are going to have a main loop that defini the start point and each time i have to think of storing the min and max value, for that i have 3 options, multiplicate the current value of the pointers, with the previous min val, with the previous max val, or keep the current val by it self. And so we do that to handle negative products, because we know that -1 * -1 => positive result. We are first going to use a memoizing cache.


O(n), where n is the length of the input. we are going to run through them once.

O(n), we are using a 2 memoizing cachz of size n.


*/


/*
     2  4  -3  5
               ^
min  2  4 -24  -120
max  2  8   3  5

     0  1   2  3

record=8
*/

public int maxProduct(int[] nums) {
	int[] minCache = new int[nums.length];
	int[] maxCache = new int[nums.length];
	
	minCache[0] = nums[0];
	maxCache[0] = nums[0];

	int record = nums[0];

	for(int i = 1; i < nums.length; i++) {
		int num1 = nums[i] * minCache[i - 1];
		int num2 = nums[i] * maxCache[i - 1];
		int min = Math.min(num1, num2);
		int max = Math.max(num1, num2);
		
		minCache[i] = Math.min(min, nums[i]);
		maxCache[i] = Math.max(max, nums[i]);

		record = Math.max(record, maxCache[i]);
	}

	return record;
}
}





