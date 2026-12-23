class Solution {

/*

time: O(n), where n is the number of element of the input. We have to run through all of them
space: O(n), using a Set wich is going to store in worst case all the input.


1, 2, 3, 3
         ^
[1, 2, 3, ]

*/


public boolean hasDuplicate(int[] nums) {
	Set<Integer> uniques = new HashSet<>();

	for(int num: nums) {
		if(!uniques.add(num)) {
			return true;
		}
	}

	return false;
}
}