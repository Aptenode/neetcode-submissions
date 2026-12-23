
class Solution {
public int[] topKFrequent(int[] nums, int k) {

	Map<Integer, Integer> storage = new HashMap<>();

	//[1,2,2,3,3,3], k = 2
	//{1,1}{2,2}{3,3}
	for(int num: nums) {
		storage.put(num, storage.getOrDefault(num, 0) + 1);
	}

	//[1,2,2,3,3,3], k = 2
	//{1,1}{2,2}{3,3}
	//[null,null,null,null,null,null,null]
	List<Integer>[] bucket = new List[nums.length + 1];

	//[1,2,2,3,3,3], k = 2
	//{3,3}
	//[null,(1),   (2), (3),null,null,null]
	//   0    1    2    3    4    5     6
	for(Map.Entry<Integer, Integer> element: storage.entrySet()) {
		Integer key = element.getKey();
		Integer value = element.getValue();

		if (bucket[value] == null) {
			bucket[value] = new ArrayList();
		}
		bucket[value].add(key);
	}


	int[] result = new int[k];
	int counter = 0;

	//[null,(1),   (2), (3),null,null,null]
	//   0    1    2    3    4    5     6
	//             I
	// [3, 2]
	for(int i = bucket.length - 1; i >= 0; i--) {
		if (bucket[i] == null) {
			continue;
		}

		for(Integer num : bucket[i]) {
			result[counter++] = num;

			if (counter == k) {
				return result;
			}
		}
	}

	return new int[] {};
}
}
