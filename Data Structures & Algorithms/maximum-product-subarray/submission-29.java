class Solution {

/*
time: O(n)
space: O(1)

     2  4  -3  5
    -3  0  -2
            ^
     0  1   2  3
min= 0
max= 0
record=0
*/

public int maxProduct(int[] nums) {
    
	int min = nums[0];
	int max = nums[0];
	int record = nums[0];

	for(int i = 1; i < nums.length; i++) {
		int current = nums[i];
		
		int product1 = min * current;
		int product2 = max * current;

		int minProduct = Math.min(product1, product2);
		int maxProduct = Math.max(product1, product2);

		min = Math.min(minProduct, current);
		max = Math.max(maxProduct, current);

		record = Math.max(record, max);
	}

	return record;
}
}
