class Solution {

/*

I'm thinking of using bucket sort algo. So I'm going first to run through each element of the array.
And add the frequencies in a map Map<Integer, Integer>.

I'm going after that to create a bucket sort List<Integer>[] i'm going to run through each element of the map

get the value of  the current key. add to the bucket at the index of the frequencie the key of the map so the number.

At the end we just need to run through the bucket backward and get the k first value.


time: O(n) we are going to run once on the input array
space: O(n) we are going to store all the input in map.

*/


/*

	nums = [1,2,2,3,3,3,4], k = 2

freqs  [{1,1},{2,2},,{3,3},{4,1}]
               ^

[(),(1,4), (2),(3),(),(),(),  ()]
 0   1    2     3   4  5  6    7

res[3,2]
    0 1
counter=2

*/


public int[] topKFrequent(int[] nums, int k) {
	
	Map<Integer, Integer> frequencies = this.getFrequencies(nums);

	List<Integer>[] bucket = new List[nums.length + 1];

	for(Map.Entry<Integer, Integer> element : frequencies.entrySet()) {
		int num = element.getKey();
		int freq = element.getValue();

		if(bucket[freq] == null) {
			bucket[freq] = new ArrayList();			
		}
	
		bucket[freq].add(num);
	}

	int[] result = new int[k];
	int counter = 0;	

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

/*

 [1,2,2,3,3,3]
      ^

  [{1,1},{2,2},,{3,3}]
*/

private Map<Integer, Integer> getFrequencies(int[] nums) {
	Map<Integer, Integer> frequencies = new HashMap<>();

	for(int num : nums) {
		frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
	}

	return frequencies;
}

}