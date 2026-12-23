class Solution {

    public int longestConsecutive(int[] nums) {

	if (nums == null || nums.length < 1) {
		return 0;
	}

// 2,20,4,10,3,4,5

	Set<Integer> numsDoublonLess = new HashSet<>(); 

	for (int number: nums) {
		numsDoublonLess.add(number);
	}

// 2,20,10,3,4,5,7,8

	int counter = 1;
	int maxCounter = 0;

	for(Integer number: numsDoublonLess) {
		if (numsDoublonLess.contains(number - 1)) {
			continue;
		}	
		
		while (numsDoublonLess.contains(number + counter)) {
			counter++;
		}		
		if (counter > maxCounter) {
			maxCounter = counter;
		}
		counter = 1;
	}
	
	return maxCounter;
}
}