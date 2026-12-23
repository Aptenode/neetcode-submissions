class Solution {
public boolean hasDuplicate(int[] nums) {
	Set<Integer> duplicate = new HashSet<>();

	//1, 2, 3, 3
	//         I
	//1  2  3  3

	for (int num : nums) {
		if (!duplicate.add(num)) {
			return true;
		}
	}   
	return false;
}
}