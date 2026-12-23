class Solution {

/*
I'm thinking of using a set. so I'm gonna run through the input and insert all values in a Set.After that with a main loop, i'm gonna run through each value of the set. With a nested loop, i'm gonna try to find if the set contain the value + 1. and so from that i just have to save the record i a variable, and update only if i find a new one.

2,20,4,10,3,4,5
i


time:O(n) where n is the length of the input. I'm going to first init the set that cost O(n) and after that i'm gonna run on it with a main loop, and with a nest try to find a new record.
space: O(n) i'm gonna store all the input element in a set.

*/

/*

2,20,10,3,4,5
        ^           
counter=20
record=4


*/

public int longestConsecutive(int[] nums) {
	if(nums.length == 0) {
		return 0;
	}

	int record = 0; 

	Set<Integer> uniqueNumbers = initSet(nums);

	for(int num: uniqueNumbers) {
        if(uniqueNumbers.contains(num - 1)) {
            continue;
        }
		int counter = num;
		while(uniqueNumbers.contains(counter + 1)) {
			counter++;
		}

		record = Math.max(record, counter - num + 1);
	}

	return record;
}


private Set<Integer> initSet(int[] nums) {
	Set<Integer> uniques = new HashSet<>();
	
	for(int num: nums) {
		uniques.add(num);
	}

	return uniques;
}
}
