class Solution {

/*
I'm thinking of using a Set<Integer>, i'm gonna add the input's values to the set. From that i'm gonna run on each value of the set, and try to find the beginning of a sequence. each time i'm gonna check if current value - 1 is present in the set. If is not, gonna with a counter count the sequence length and save the record in a variable.


time: O(n) we are going to run through the input arrays once. In addition we are going to run through set values once too.
space: O(n) we are going to store all the input's values in the a Set<Integer>.

*/


/*
	2,20,4,10,3,4,5
        
        2 20 4 10 3 5
                    ^
record=4;
counter=5;

*/

public int longestConsecutive(int[] nums) {
 	Set<Integer> uniques = this.initSet(nums);
	int record = 0;

	for(int currentNum: uniques) {
		if(uniques.contains(currentNum - 1)) {
			continue;
		}
		int counter = currentNum;

		while(uniques.contains(counter + 1)) {
			counter++;
		}
		
		record = Math.max(record, counter - currentNum + 1);
	}

	return record;
}


/*
	2,20,4,10,3,4,5
        
        2 20 4 10 3 5
*/
private Set<Integer> initSet(int[] nums) {
	Set<Integer> results = new HashSet<>();

	for(int num: nums) {
		results.add(num);
	}

	return results;
}

}