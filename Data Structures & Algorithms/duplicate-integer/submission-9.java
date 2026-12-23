class Solution {

/*

time: O(n)
space: O(n)

*/


/*
	 [1, 2, 3, 3]
                   ^
[1,2,3]
*/

public boolean hasDuplicate(int[] nums) {
	Set<Integer> uniques = new HashSet<>();

	for(int num: nums) {
		if(uniques.add(num) == false) {
			return true;
		}
	}

	return false;
}
}