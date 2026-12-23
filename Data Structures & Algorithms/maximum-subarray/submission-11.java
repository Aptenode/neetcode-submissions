class Solution {


/*

I'm thinking of DP and Bottom up approach, with only primitive variable so , the idea it's to run through the array.
and chose to keep the current num (so begining a new sequence) or keep the current num + last sum stored.
And so we are going to each step keep the max record of all the process.

O(n) we are going to run through all the value once.

O(1) we are going to use only primitive value so it's fix.

*/

/*
        [2,-3,4,-2,2,1,-1,4]
              ^
         0  1 2  3 4 5  6 7
   sum   2 -1
   reco  2  2

*/

public int maxSubArray(int[] nums) {
    

	int sum = nums[0];
	int record = nums[0];

	for(int i = 1; i < nums.length; i++) {
		sum = Math.max(nums[i], sum + nums[i]);

		record = Math.max(record, sum);
	}

	return record;
}
}
