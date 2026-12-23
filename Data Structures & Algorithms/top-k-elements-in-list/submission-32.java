
class Solution {
public int[] topKFrequent(int[] nums, int k) {

	Map<Integer, Integer> frequencies = new HashMap<>();
        //[1,2,2,3,3,3], k = 2
	//       ^

	for(int num: nums) {
		frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
	}

	//{1,1}{2,2}{3,3}

	//[null,(1),  (2), (3), null,null, null]
	//  0    1     2    3    4    5     6

	List<Integer>[] bucket = new List[nums.length + 1];

	for(Map.Entry<Integer, Integer> element: frequencies.entrySet()) {
		int key = element.getKey();
		int value = element.getValue();
		if(bucket[value] == null) {
			bucket[value] = new ArrayList<>();
		}
		bucket[value].add(key);
	}
	//counter=2 //res=[3,2]
	//[null,(1),  (2), (3), null,null, null]
	//             ^
	//  0    1     2    3    4    5     6

	int counter = 0;
	int[] result = new int[k];

	for(int i = bucket.length - 1; i >= 0; i--) {
		if(bucket[i] == null) {
			continue;
		}
		for(int num : bucket[i]) {
			result[counter++] = num;
			if(counter == k) {
				return result;
			}
		}
	}

	return new int[] {};
}
}
