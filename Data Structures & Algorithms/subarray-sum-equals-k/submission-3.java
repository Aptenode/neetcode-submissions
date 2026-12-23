class Solution {

/*     
    time: O(N)
    space: O(N)


[2,-1,1,2], k = 2
        ^

sum=2
target=0
map=[(0,1)(2,2)(1,1)]

record=2
*/

public int subarraySum(int[] nums, int k) {
	Map<Integer, Integer> map = new HashMap<>();
	map.put(0,1);

	int record = 0;
	int prefixSum = 0;
	for(int i = 0; i < nums.length; i++) {
		prefixSum += nums[i];
		int target = prefixSum - k;
		record += map.getOrDefault(target, 0);
		map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
	}

	return record;
}
}