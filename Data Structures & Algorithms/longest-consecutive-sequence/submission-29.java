class Solution {

/*

I'm thinking of using a Set<Integer> i'm gonna store all the value in a set and run through each value. Each time i'm gonna check if it's the begining of a suite. If it's not i am going to skip, if it is i'm gonna try to find a new record in terme of length.

time: O(n) where n is the number of element of the input, i'm gonna run through each of them once.
space: O(n) i'm gonna store all the input in the set, in worst case.


*/


/*
       2  20  4  10  3  5
              ^ 
counter = 20
record=4
*/

public int longestConsecutive(int[] nums) {

	Set<Integer> unique = this.initSet(nums);
	int record = 0;
	
	for(int num : unique) {
		if(unique.contains(num - 1)) {
			continue;
		}
		
		int counter = num;

		while(unique.contains(counter + 1)) {
			counter++;
		}
		
		record = Math.max(record, counter - num + 1);
	}
	
	return record;
}

private Set<Integer> initSet(int[] nums) {
	Set<Integer> unique = new HashSet<>();

	for(int num: nums) {
		unique.add(num);
	}

	return unique;
}

}
