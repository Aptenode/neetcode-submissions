class Solution {


/*

      1  2  0  1  0
      1  2  1  0  1
      2  5  0  0  0
                  ^  
maxReach6
      0  1  2  3  4


I'm think of runing through each value once. With a main loop until i < nums.length.
At each index we add the value behind the index to i. And so jump afater jump we try to reach the last index.


Time: O(n) where n is the length of the input, and so in worst we are going to run through all the values.
space: O(1) we are going to use only primitive value.

// After talking to Gemini:


We can think of running through the array like a gaz tank. We are running through each value and use a counter. The counter is going to store the max index that we can reach. And so each time from i we are going to do i + nums[i] and check if we have a new record, in terme of index we can reach. If at the end we are able to reach the last index so nums.length - 1 we return true. else we return false.
Time: O(n) where n is the length of the input, and so iwe are going to run through all the values once.
space: O(1) we are going to use only primitive value.

*/

/*

          
          1  2  1  0  1
          2  5  0  0  0
          1  2  0  1  0
                   ^  
maxReach3
          0  1  2  3  4

*/


public boolean canJump(int[] nums) {
	
	int maxReach = 0;

	for(int i = 0; i < nums.length; i++) {
		if(maxReach < i) {
			return false;
		}
		maxReach = Math.max(maxReach, i + nums[i]);

		
	}    

	return true;
}
}








