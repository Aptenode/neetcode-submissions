class Solution {


/*
I'm thinking of DP, beacause we speek about contiguous value, i'm not going to use Top down approach with recursivity. I'm gonna directly use the Bottom up approach.
So i'm gonna first to use an memoizing cache, in fact two memoizing cache, the first to store the maximum value and second the minimul to handle negative product.

So i'm gonna with a main loop to start a 1. instantiate the min and max value to the value behind the nums[0].

And so each time, i'm gonna try to update the min cache by getting the minimum between the product of nums[currentIndex] and min[currentIndex - 1] or just nums[currentIndex];
on the same pattern for the maximum.
We have to get the record each time/lap in a variable and return it at the end.

time: O(n) where n is the length of the input we have to run through each value once.
space: O(n) we are going to store min and max value in arrays so O(n) + O(n)  => O(2n) => O(n)  

*/

/*
     [  2  4  -3  5  ]
                  ^
min  [  2  4 -24  0  ]
max  [  2  8  -3  0  ]
        0  1   2  3   
        
record= 8
*/

public int maxProduct(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	}

	int[] min = new int[nums.length];
	int[] max = new int[nums.length];

	min[0] = nums[0];
	max[0] = nums[0];

	int maxRecord = Integer.MIN_VALUE;

	for(int i = 1; i < nums.length; i++) {
		int currentVal = nums[i];

		int num1 = min[ i - 1] * currentVal; 
		int num2 = max[ i - 1] * currentVal;
		
		int currentMin = Math.min(num1, num2);
		int currentMax = Math.max(num1, num2);

		min[i] = Math.min(currentVal, currentMin);
		max[i] = Math.max(currentVal, currentMax);
	
		maxRecord = Math.max(maxRecord, max[i]);
	}

	return maxRecord;
}
}