class Solution {

/*     
    time: O(N)
    space: O(N)

    [2,-1,1,2], k = 2
            ^
prefixSum=4
target=2

map=[(0,1),(2,2)(1,1)(4,1)]
total=4
*/
public int subarraySum(int[] nums, int k) {
	Map<Integer, Integer> map = new HashMap<>();
	int total = 0;
	int prefixSum = 0;

	map.put(0,1);
	
	for(int num : nums) {
		prefixSum += num;
		int target = prefixSum - k;
	
		if(map.containsKey(target)) {
			total += map.get(target);
		}
		
		map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
	}

	return total;
    
}
}