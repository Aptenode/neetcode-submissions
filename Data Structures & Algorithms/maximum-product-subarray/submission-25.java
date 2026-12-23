class Solution {

/*

I'm thinking of an iterative approach, because of the notion of contiguous non-empty sequence of elements.
I'm thinking of each time find a new record.
So we have to use a pointer to run through each element of the input.
And each time handle 3 states to find the new record.
First it's to do the product of the previous min value and the current val
Second it's to do the product of the previous max value and the current val
From the two products, find the current max and the min and compare the current val and the current min to update the previous min value, do the same for the max.
And at the end compare the current record with the previous max.

time: O(n) we are going to run through the input once
space: O(1) we are going to use only primitive variable.


*/

/*
      2   4   -3   5
          ^
      0   1    2   3

p1=8
p2=8
min=4
max=8
record=8


*/

public int maxProduct(int[] nums) {

	int min = nums[0];
	int max = nums[0];
	int record = nums[0];
	
    	for(int i = 1; i < nums.length; i++) {
		int num = nums[i];
		int product1 = min * num;
		int product2 = max * num;

		int currentMin = Math.min(product1, product2);
		int currentMax = Math.max(product1, product2);

		min = Math.min(num, currentMin);
		max = Math.max(num, currentMax);

		record = Math.max(record, max);

	}


	return record;
}
}







