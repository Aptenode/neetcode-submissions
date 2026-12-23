class Solution {
int longestConsecutive(int[] nums) {
	if (nums.length < 1) {
		return 0;
	}

	Set<Integer> uniques = new HashSet<>();
	
	// 2 20 4 10 3 4 5

	for(int num : nums) {
		uniques.add(num);
	}

	int maxSeq = 1;
	int counter = 1;

	// 2 20 4 10 3 5

	for(Integer num: uniques) {
		if (uniques.contains(num - 1)) {
			continue;
		}

		while (uniques.contains(num + counter)) {
			counter++;
		}
		maxSeq = Math.max(maxSeq, counter);
		counter = 1;
	}

	return maxSeq;
}
}