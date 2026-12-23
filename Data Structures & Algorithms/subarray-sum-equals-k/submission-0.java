class Solution {

/*     
    time: O()
    space: O()

N=20 000


Prefix sum + haspMap

[2,-1,1,2]  k = 2
 ^
 0  1 2 3
prefixSum=4
map[(0,3)(1,1)]
record=2
*/

public int subarraySum(int[] nums, int k) {
 	Map<Integer, Integer> map = new HashMap<>();
	map.put(0,1);
	int prefixSum = 0;	
	int record = 0;

	for(int num : nums) {
		prefixSum += num;
		int target = prefixSum - k;
		if(map.containsKey(target)) {
			record += map.get(target);
		}
		map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
	}  
	return record;
}
}