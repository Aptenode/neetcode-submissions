class Solution {
int longestConsecutive(int[] nums) {

	Set<Integer> uniqueNums = new HashSet<>();
	//2 20 4 10 3 4 5
	for(int num: nums) {
		uniqueNums.add(num);
	}

	//2 20 10 3 4 5
	//          i
	//counter = 3
	int counter = 1; 
	int record = 0;

	for(Integer num : uniqueNums) {
		if (uniqueNums.contains(num - 1)) {
			continue;
		}
		while(uniqueNums.contains(num + counter)) {
			counter++;
		}
		record = Math.max(record, counter);
		counter = 1;
	}

	return record;
}
}