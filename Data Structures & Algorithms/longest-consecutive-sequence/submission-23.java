class Solution {

/*

I'm thinking of using a set. I have to run through the set. and try to find a value that doesn't get a ancestor (itself - 1). That meants it's the begining of a suits. from that we can use a nested loop to do the start point + 1 until we find no more value. We can store the record.

time: O(n), Despite the nested loop, we are going to process only if the startpoint as no ancestor. so n is the length of the input in worst case.
space: O(n) we are going in worst case to store all the input in the set.

*/


/*
[2,20,4,10,3,4,5]
[2,20,4,10,3,5]
      ^
record=0
*/
public int longestConsecutive(int[] nums) {
	Set<Integer> uniques = this.initSet(nums);
	int record = 0;
	for(int num : uniques) {
		if(uniques.contains(num - 1)) {
			continue;
		}
		
		int current = num;
		while(uniques.contains(current + 1)) {
			current++;
		}
		record = Math.max(record, current - num + 1);	
	}

	return record;
}

private Set<Integer> initSet(int[] nums) {
	Set<Integer> uniques = new HashSet<>();	


	for(int num : nums) {
		uniques.add(num);
	}

	return uniques;
}


}
