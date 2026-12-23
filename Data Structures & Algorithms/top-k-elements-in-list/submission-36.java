class Solution {

/*     
    

1,2,2,3,3,3
^
1=1
2=2
3=3

minHeap=[2,3]
I could have think doing something with a minHeap in time O(nlogk)
But we could do better.

time: O(n)
space: O(n)

1,2,2,3,3,3
[{1,(1)},{2,(2)}{3,(3)}]

[. (1)(2)(3) . . .]
       ^
 0  1  2  3  4 5 6

k=0
[3,2]
*/


/*


[.,(1),(2),(3),.,.,.]
        ^
 0  1   2   3 4 5 6
                    
[3 2]
 0 1

counter=2
*/

public int[] topKFrequent(int[] nums, int k) {
	Map<Integer, Integer> frequencies = initFrequenciesMap(nums);

	List<Integer>[] bucket = initBucket(frequencies, nums.length + 1);
	

	int[] result = new int[k];
	int counter = 0;

	for(int i = bucket.length - 1; i >=0; i--) {
		List<Integer> current = bucket[i];
		if(current == null) {
			continue;
		}

		for(int num: current) {
			result[counter++]= num;
			if(counter == k) {
				return result;
			}	
		}
	}

	return new int[] {};
}

/*

[{1,1}{2,2}{3,3}] l=6
        ^

[.,(1),(2),(3),.,.,.]
 0  1   2   3 4 5 6

*/


private List<Integer>[] initBucket(Map<Integer, Integer> frequencies, int length) {
	List<Integer>[]	bucket = new List[length];

	for(Map.Entry<Integer, Integer> element: frequencies.entrySet()) {
		int value = element.getKey();
		int freq = element.getValue();
		if(bucket[freq] == null) {
			bucket[freq] = new ArrayList<>();
		}
		bucket[freq].add(value);
	}
	
	return bucket;
}


/*

1,2,2,3,3,3
          ^

[{1,1}{2,2}{3,3}]

*/

private Map<Integer, Integer> initFrequenciesMap(int[] nums) {
	Map<Integer, Integer> frequencies = new HashMap<>();

	for(int num: nums) {
		frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
	}

	return frequencies;
}

}







