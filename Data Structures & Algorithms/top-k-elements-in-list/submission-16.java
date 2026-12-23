
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
	
	Map<Integer, Integer> frequencyByNumber = new HashMap<>();
	
	for(int number: nums) {
		frequencyByNumber.put(number, frequencyByNumber.getOrDefault(number, 0) + 1);
	}

	List<Integer>[] bucket = new List[nums.length + 1];
	
	for(Map.Entry<Integer, Integer> element : frequencyByNumber.entrySet()) {
		Integer frequency = element.getValue(); 
		Integer number = element.getKey();
		if (bucket[frequency] == null) {
			bucket[frequency] = new ArrayList();
		}
		bucket[frequency].add(number);
	}

	int[] res = new int[k];
	int counter = 0;
	for(int i = bucket.length - 1; i >= 0; i--) {
		if (bucket[i] == null) {
			continue;
		}
		for(Integer number : bucket[i]) {
			res[counter++] = number;	
			if (counter == k) {
				return res;
			}
		}
	}

	return new int[] {};
}
}
