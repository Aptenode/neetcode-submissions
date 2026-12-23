class Solution {


/*


time: O(n)
space: O(1)

*/


/*
	2 4 -3 5
          ^    
min=2
max=2
record=2
*/

public int maxProduct(int[] nums) {
    
	int min = nums[0];
	int max = nums[0];
	int record = nums[0];


	for(int i = 1; i < nums.length; i++) {
		int current = nums[i];

		int product1 = min * current;
		int product2 = max * current;

		int currentMin = Math.min(product1, product2);
		int currentMax = Math.max(product1, product2);

		min = Math.min(current, currentMin);
		max = Math.max(current, currentMax);

		record = Math.max(record, max);
	}

	return record;
}
}
