class Solution {
public int[] twoSum(int[] nums, int target) {
	Map<Integer, Integer> storage = new HashMap<>();
	//[3,4,5,6] // target = 7;
	//   I
	//{3,0}
	for(int i = 0; i < nums.length; i++) {
		int diff = target - nums[i];
		if (storage.containsKey(diff)) {
			return new int[] { storage.get(diff), i };
		}
		storage.put(nums[i], i);
	}	
	return new int[] {};
}	

}
