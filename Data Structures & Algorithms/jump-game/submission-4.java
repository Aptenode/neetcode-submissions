class Solution {

/*



I'm thinking of the back pack algorithm, a greedy
So i'm going to run through the input once. And each time save the record in terme of max index able to reach.
And so each time, first I'm checking if I have the right to continue if record >= i.
I just need to update the record if it's possible.



      1  2  0  1  0
                  ^
      0  1  2  3  4

maxToReach=4

*/

public boolean canJump(int[] nums) {
	int maxToReach = 0;

	for(int i = 0; i < nums.length; i++) {
		if(i > maxToReach) {
			return false;
		}

		maxToReach = Math.max(maxToReach, i + nums[i]);
	}


	return true;
}
}