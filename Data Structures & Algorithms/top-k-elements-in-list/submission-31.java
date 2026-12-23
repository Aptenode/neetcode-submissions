
class Solution {
public int[] topKFrequent(int[] nums, int k) {

	Map<Integer, Integer> storage = new HashMap<>();

	//1,2,2,3,3,3
	//{1:1}{2:2}{3:3}
	for(int num : nums) {
		storage.put(num, storage.getOrDefault(num, 0) + 1);
	}



	List<Integer>[] bucket = new List[nums.length + 1];

	//{1:1}{2:2}{3:3}
	//            I
	//[null,  (1), (2),  (3), null, null, null]
	//   0     1    2     3     4     5      6

	for(Map.Entry<Integer, Integer> element: storage.entrySet()) {
		int num = element.getKey();
		int occurency = element.getValue();

		if (bucket[occurency] == null) {
			bucket[occurency] = new ArrayList();
		}				
		bucket[occurency].add(num);
	}

	int[] result = new int[k];
	int counter = 0;


	//[null,  (1), (2),  (3), null, null, null]
	//              I
	//   0     1    2     3     4     5      6
	//counter= 0
	//res = [3, 2]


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
