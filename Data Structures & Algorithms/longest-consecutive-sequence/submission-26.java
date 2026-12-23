class Solution {


/*

I'm thinking of using a Set<Integer>, i'm gonna first insert all the values in the set. After i'm gonna run through all the Set.
And each time try to find the begining of a suites. If we find one, with a nested loop we try to find a new record.
At the end we return the record.

time: O(n) we are to run through the input once.
space: O(n) where n is the number of element store in the set, in worst case it's going to be the size of the input.


*/


/*
 [2,20,4,10,3,4,5]
 
 [2,20,4,10,3,5]
       ^
record = 1;
*/

public int longestConsecutive(int[] nums) {
	Set<Integer> uniques = this.initSet(nums);    

	int record = 0;
	
	for(int num: uniques) {
		if(uniques.contains(num - 1)) {
			continue;
		}

		int counter = num;

		while(uniques.contains(counter + 1)) {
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