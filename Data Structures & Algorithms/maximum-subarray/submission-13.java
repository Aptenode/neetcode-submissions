class Solution {

/*

time: O(n)
space: O(1)

2
                 i
2  
0  1 2  3 4 5  6 7              

prev=8
record=8
*/

public int maxSubArray(int[] nums) {

	int previous = nums[0];
	int record = previous;

	for(int i = 1; i < nums.length; i++) {
		int sum = nums[i] + previous;
		previous = Math.max(sum,  nums[i]);
		record = Math.max(record, previous);
	}

	return record;
}
}
