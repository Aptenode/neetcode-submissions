class Solution {

/*

1,2,0,1,0
        ^
1,2,1,0,1
^

0 1 2 3 4

3

time:O(n)
space: O(1)


*/

/*
1,2,1,0,1
        ^

0 1 2 3 4

record=3
*/

public boolean canJump(int[] nums) {
    
	int record = 0;

	for(int i = 0; i < nums.length; i++) {
		if(record < i) {
			return false;
		}

		record = Math.max(record, i + nums[i]);
		
	}

	return true;

}
}
