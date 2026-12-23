class Solution {

/*

I'm thinking of using an set, and i'm going to run through all the input and insert each value in the set. If any insertion return false, i'm gonna return true meaning there is a doublon.

time: O(n) where n is the number of input.
space: O(n), in worst case i'm storing the length of the input in the set so n.

*/


/*
[1, 2, 3, 3]
          ^
[1,2,3]
*/

public boolean hasDuplicate(int[] nums) {
	Set<Integer> duplicate = new HashSet<>();

	for(int num : nums) {
		if(!duplicate.add(num)) {
			return true;
		}
	}


	return false;
}
}