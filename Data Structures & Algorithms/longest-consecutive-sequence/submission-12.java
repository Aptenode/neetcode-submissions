class Solution {

public int longestConsecutive(int[] nums) {
	if (nums.length < 1) {
		return 0;
	}
	// 2,20,4,10,3,4,5
	Set<Integer> uniqueValues = new HashSet<>();

	for (int num: nums) {
		uniqueValues.add(num);
	}

	// 2,20,4,10,3,5
	
	int i = 0;
	int counter = 1;
	int recordSequence = 0;

    for (Integer num: uniqueValues) {
        if (uniqueValues.contains(num - 1)) {
			continue;
		}

        while(uniqueValues.contains(num + counter)) {
			counter++;
		}

        recordSequence = Math.max(recordSequence, counter);
		counter = 0;
		i++;

    }

	return recordSequence;
}
}