class Solution {

/*

I'm thinking of using DP with a Bottom up approach due to the fact that we are handling a contigous result. I would have been counter intuitive to use a top down approach.

We have tow each time save the min value of the product and the highest. And save the record.
With a loop we are going to start at index 1 and init the min and max current val to the value at the index 0.


time: O(n) we are running on the input once.
space: O(1) i'm only using primitive variable.

       2,4,-3,5
              ^
min=2
max=2
record=8




*/


/*

       -3,0,-2
             ^
p1=0
p2=0

min=0
max=0
record=0

*/

public int maxProduct(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	}

	int record = nums[0];
	int min = nums[0];
	int max = nums[0];
	
	for(int i = 1; i < nums.length; i++) {
		int current = nums[i];

		int tmp1 = current * min;
		int tmp2 = current * max;

		int tmpMin = Math.min(tmp1, tmp2);
		int tmpMax = Math.max(tmp1, tmp2);
		
		min = Math.min(current, tmpMin);
		max = Math.max(current, tmpMax);

		record = Math.max(record, max);
	}

	return record;

}
}







