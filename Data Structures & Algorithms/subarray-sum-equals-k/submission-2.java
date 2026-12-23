class Solution {

/*     
    time: O(N)
    space: O(N)

[2,-1,1,2], k = 2
        ^

prefixSum=4
target=2
map[(0,1)(2,2)(1,1)(4,1)]
result=4

*/

public int subarraySum(int[] nums, int k) {
	Map<Integer, Integer> frequencies = new HashMap<>();
	frequencies.put(0,1);
	int prefixSum = 0;
	int result = 0;

	for(int num: nums) {
		prefixSum += num;
		int target = prefixSum - k;
		if(frequencies.containsKey(target)) {
			result += frequencies.get(target);
		}
		
		frequencies.put(prefixSum, frequencies.getOrDefault(prefixSum, 0) + 1);
	}

	return result;
}
}