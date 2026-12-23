class Solution {

/*
2,4,-3,5
     ^
min=-24
max=-3
record=8

time: O(n)
space:O(1)

*/


/*

2,4,-3,5
     ^
0 1  2 3
min=4
max=8
record=8

*/

public int maxProduct(int[] nums) {
    

	int min = nums[0];
	int max = nums[0];
	int record = nums[0];


	for(int i = 1; i < nums.length; i++) {
		int current = nums[i];
	
		int product1 = current * min;
		int product2 = current * max;

		int currentMin = Math.min(product1, product2);
		int currentMax = Math.max(product1, product2);

		min = Math.min(current, currentMin);
		max = Math.max(current, currentMax);
	
		record = Math.max(record, max);
	}

	return record;
}
}
