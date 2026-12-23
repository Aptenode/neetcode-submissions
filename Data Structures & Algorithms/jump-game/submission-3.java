class Solution {

/*

I'm thinking of using an iterative approach. We are going to run through the array with a main loop and use an accumulator variable to determine the max index, the record that we can reach.
And so

time: O(n) we are going to run through each input's element once.

space: O(1) we are only using primitive variable.

*/

/*

5,3,0,0,0
^
0 1 2 3 4

max=3
*/

public boolean canJump(int[] nums) {
    
	int maxReach = 0;

	for(int i = 0; i < nums.length; i++) {
		if(maxReach < i) {
			return false;
		}
		maxReach = Math.max(maxReach, i + nums[i]);
		if(maxReach >= nums.length) {
			return true;
		}
	}
	return true;

}
}