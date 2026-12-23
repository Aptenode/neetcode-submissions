class Solution {

/*

I'm thinking of using DP and Bottom Up approach, and not Top down approach due to the fact that we are looking for contiguous sub array.

I'm gonna run through the array once.
And each time i'm gonna save the min and max value of the current sequence and/or the new one.

time: O(n) we are going to run through input once.
space: O(1) we are only using primitive variable.

*/


/*
        -3,0,-2
             ^
p1=0
p2=0

currentMin=0
currentMax=0

min=0
max=0

record=0

*/

public int maxProduct(int[] nums) {

	int record = nums[0];
	int min = nums[0];
	int max = nums[0];
	
	for(int i = 1; i < nums.length; i++) {
		int num = nums[i];

		int product1 = num * min;
		int product2 = num * max;

		int currentMin = Math.min(product1, product2);
		int currentMax = Math.max(product1, product2);

		min = Math.min(num, currentMin);
		max = Math.max(num, currentMax);

		record = Math.max(record, max);
	}

	return record;
}
}

















