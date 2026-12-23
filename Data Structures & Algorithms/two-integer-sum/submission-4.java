class Solution {


/*

time: O(n) where n is the number of element of the input. I'm going to run through the array each time. 
space: O(n), i'm going to use a map to store the element at index i and the index if the result of target - nums[i] is not present in the map. So in worst case n elements are going to be store in the map

 3  4  5  6  // target = 7
    ^
 0  1  2  3
res = 
[{3,0}]
*/

public int[] twoSum(int[] nums, int target) {
	Map<Integer, Integer> coordinates = new HashMap<>();


	for(int i = 0; i < nums.length; i++) {
		int result = target - nums[i];
		if(coordinates.containsKey(result)) {
			return new int[] {coordinates.get(result), i};
		}
		coordinates.put(nums[i], i);
	}

	return new int[] {};
}	

}