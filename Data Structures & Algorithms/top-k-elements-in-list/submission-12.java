
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
	if (nums == null) {
		throw new IllegalArgumentException("The input can't be null");
	}
	Map<Integer, Integer> frequencies = new HashMap<>();
	
	for (int num : nums) {
		frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
	}
	
	List<Integer>[] bucket = new List[nums.length + 1];


// 	1,5,5,5,2,2,3,3,3

// 1:1
// 5:3
// 2:2
// 3:3

	for(Map.Entry<Integer, Integer> number: frequencies.entrySet()) {
		Integer num = number.getKey();
		Integer frequency = number.getValue();
		if (bucket[frequency] == null) {
			bucket[frequency] = new ArrayList();
		}
		bucket[frequency].add(num);
	}

// 1:1
// 2:2
// 3:5,3
// 4:null
	int cmpt = 0;
	int[] result = new int[k];	

	for(int i = bucket.length - 1; i >= 0; i--) {
		if (bucket[i] == null) {
			continue;
		}
		for(Integer num: bucket[i]) {
			result[cmpt++] = num;
			if (cmpt == k) {
				return result;
			}
		}
	}
	return new int[] {};
}
}
