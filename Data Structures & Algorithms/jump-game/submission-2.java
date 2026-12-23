class Solution {


/*

I'm thinking of using iterative approache. With brut it would have been possible to do it recursively to generate all the possibilities so the decision tree. But i think with an loop and variable its possible to do it. We are going to store max index we can reach, and try each time to find a new record. If at any time we have i > maxReach we can return false. Else we can return true
          1  2  1  0  1
          1  2  0  1  0
                   ^
          0  1  2  3  4
maxReach=3



time: O(n) where n is the size of the input, we are going to run through all of them once.
space: O(1) we are going to use only primitive values.


*/

/*
          1  2  1  0  1
          1  2  0  1  0
             ^
          0  1  2  3  4
maxReach=3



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
