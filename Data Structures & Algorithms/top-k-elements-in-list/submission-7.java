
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
	for(Map.Entry<Integer, Integer> frequencyElem : frequencies.entrySet()) {
		Integer number = frequencyElem.getKey();
		Integer frequency = frequencyElem.getValue();
		if (bucket[frequency] == null) {
			bucket[frequency] = new ArrayList();
		}
		bucket[frequency].add(number);
	}
	
	int cmpt = 0;
	int[] result = new int[k];


	for (int i = bucket.length - 1; i >= 0; i--) {
		List<Integer> frequency = bucket[i];
		if (frequency != null) {
			for (Integer element : frequency) {
				result[cmpt] = element;
				cmpt++;
				if (cmpt == k) {
					return result;
				}
			}
		} 

	}

	return new int[] {};
}	
}
