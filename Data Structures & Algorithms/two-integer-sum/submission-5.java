class Solution {

/*
nums = [3,4,5,6], target = 7
        ^
        0 1 2 3

       target - nums[i] => map.contains




map=[3,0]

time: O(n)
space: O(n)


*/

/*

        3 4 5 6  target = 7
          ^
        0 1 2 3
wantedValue=3
[{3, 0}]


*/


public int[] twoSum(int[] nums, int target) {

	Map<Integer, Integer> map = new HashMap<>();

	for(int i = 0; i < nums.length; i++) {
		int wantedValue = target - nums[i];
		if(map.containsKey(wantedValue)) {
			return (new int[] {map.get(wantedValue), i});
		}
		map.put(nums[i], i);
	}
    
	return new int[] {-1};
}
}
