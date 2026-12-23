class Solution {
/*
I'm thinking of using a Set<Integer>, first i'm gonna copy the input in the set.
After i'm gonna run throught the set with a main loop, until i reach a value which doesn't have ancestor in a suite. And so with a nest loop i'm gonna run through this start point one by one until we find Nothing, and so we have to store the record, and try to beat it next run.

time: O(n), where n is the length of the input.
space: O(n), we are going to store in the set all the input.

[2,20,4,10,3,4,5]
           ^
*/



/*
[2,20,4,10,3,5]
             ^

counter=5
lengthRecord=4
*/
public int longestConsecutive(int[] nums) {
	Set<Integer> uniqueNumbers = this.initSet(nums);
	int lengthRecord = 0;

	for(int num : uniqueNumbers) {
		if(uniqueNumbers.contains(num - 1)) {
			continue;
		}
		int counter = num;
		while(uniqueNumbers.contains(counter + 1)) {
			counter++;
		}
		lengthRecord = Math.max(lengthRecord, counter - num + 1);
	}

	return lengthRecord;
}

/*
[2,20,4,10,3,4,5]
               ^
[2,20,4,10,3,5]
*/
private Set<Integer> initSet(int[] nums) {
	 Set<Integer> uniqueNumbers = new HashSet<>();

	for(int num : nums) {
		uniqueNumbers.add(num);
	}

	return uniqueNumbers;
}

}