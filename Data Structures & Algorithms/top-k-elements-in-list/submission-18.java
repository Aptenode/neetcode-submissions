
class Solution {
public int[] topKFrequent(int[] nums, int k) {
	if (nums.length < 2) {
		return new int[] { 1 };
	}

	Map<Integer, Integer> freqCounter = new HashMap<>();

	for(int num : nums) {
		freqCounter.put(num, freqCounter.getOrDefault(num, 0) + 1);
	}
	
	
	List<Integer>[] bucket = new List[nums.length + 1];

	for(Map.Entry<Integer, Integer> element : freqCounter.entrySet()) {
		int freq = element.getValue();
		int number = element.getKey();
		if (bucket[freq] == null) {
			bucket[freq] = new ArrayList();
		}
		bucket[freq].add(number);		
	}
	
	int[] result = new int[k];
	int counter = 0;
	
	for(int i = bucket.length - 1; i >= 0; i--) {
		if (bucket[i] == null) {
			continue;
		}

		for (Integer num: bucket[i]) {
			result[counter++] = num;

			if (counter == k) {
				return result;
			}
		}
	}

	return new int [] {};

}
}
